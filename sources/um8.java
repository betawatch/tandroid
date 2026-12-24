// default package

import android.content.Context;
import android.content.DialogInterface;
import android.net.Uri;
import android.os.Bundle;
import android.text.style.CharacterStyle;
import android.text.style.ClickableSpan;
import android.text.style.URLSpan;
import android.view.View;
import java.net.URLDecoder;
import org.scilab.forge.jlatexmath.TeXSymbolParser;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_account_saveMusic;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class um8 extends xqb {
    public final /* synthetic */ lwb A0;
    public final /* synthetic */ cb3 B0;
    public final /* synthetic */ jn8 C0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public um8(jn8 jn8Var, Context context, cb3 cb3Var, lwb lwbVar, cb3 cb3Var2) {
        super(context, cb3Var);
        this.C0 = jn8Var;
        this.A0 = lwbVar;
        this.B0 = cb3Var2;
    }

    @Override // xqb
    public final void F(co coVar) {
        if (coVar != null) {
            jn8 jn8Var = this.C0;
            if (jn8Var.u1 != null) {
                TLRPC.Document document = coVar.document;
                if (document == null) {
                    document = rn.e(jn8Var.g2, coVar.documentId);
                }
                if (document != null) {
                    qm8 qm8Var = jn8Var.G0;
                    cb3 cb3Var = this.B0;
                    w51 h = new d61(qm8Var, cb3Var).h(document, 2, new n18((Object) this, (Object) this.A0, (Object) cb3Var, (byte) 2));
                    if (h != null) {
                        h.a = 1;
                        h.k(true);
                    }
                }
            }
        }
    }

    @Override // xqb
    public final void G(CharacterStyle characterStyle, View view) {
        lwb lwbVar = this.A0;
        e eVar = lwbVar.f;
        boolean z = characterStyle instanceof otc;
        jn8 jn8Var = this.C0;
        if (z) {
            TLRPC.User a2 = pq7.v1(jn8Var.g2).a2(Utilities.A(((otc) characterStyle).getURL()));
            if (a2 != null) {
                pq7.v1(jn8Var.g2).N3(a2, null, eVar, 0);
                return;
            }
            return;
        }
        if (!(characterStyle instanceof ltc)) {
            if (characterStyle instanceof URLSpan) {
                M(2, ((URLSpan) characterStyle).getURL(), characterStyle, characterStyle instanceof ntc);
                return;
            }
            if (characterStyle instanceof ktc) {
                ((ktc) characterStyle).a();
                new d61(jn8Var.G0, this.B0).i(xo6.M0(2131743640, null)).j();
                return;
            } else {
                if (characterStyle instanceof ClickableSpan) {
                    ((ClickableSpan) characterStyle).onClick(view);
                    return;
                }
                return;
            }
        }
        String url = ((ltc) characterStyle).getURL();
        if (url != null && (url.startsWith("#") || url.startsWith("$"))) {
            if (url.contains("@")) {
                lwbVar.L(new fr5(url, null));
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 3);
            bundle.putString("hashtag", url);
            lwbVar.L(new f07(bundle, null));
            return;
        }
        String c = m31.c(url);
        if (c == null) {
            M(0, url, characterStyle, false);
            return;
        }
        String lowerCase = c.toLowerCase();
        if (url.startsWith("@")) {
            pq7.v1(jn8Var.g2).M3(lowerCase, eVar, 0, null);
        } else {
            M(0, url, characterStyle, false);
        }
    }

    @Override // xqb
    public final void H(final URLSpan uRLSpan, final View view, adb adbVar) {
        String str;
        final String url = uRLSpan.getURL();
        String url2 = uRLSpan.getURL();
        try {
            try {
                Uri parse = Uri.parse(url2);
                url2 = m31.x(parse, null, null, m31.a(parse.getHost()), null);
            } catch (Exception e) {
                tk4.g(e, false);
            }
            str = URLDecoder.decode(url2.replaceAll("\\+", "%2b"), "UTF-8");
        } catch (Exception e2) {
            tk4.g(e2, true);
            str = url2;
        }
        try {
            performHapticFeedback(0, 1);
        } catch (Exception unused) {
        }
        Context context = getContext();
        final cb3 cb3Var = this.B0;
        i01 i01Var = new i01(1, (h8c) cb3Var, context, false);
        i01Var.E();
        i01Var.R = str;
        i01Var.S = false;
        i01Var.T = true;
        jn8 jn8Var = this.C0;
        in8 in8Var = jn8Var.s1;
        CharSequence[] charSequenceArr = (in8Var == null || in8Var.a()) ? new CharSequence[]{xo6.M0(2131747379, null), xo6.M0(2131751690, null)} : new CharSequence[]{xo6.M0(2131747379, null)};
        DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() { // from class: sm8
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                um8 um8Var = um8.this;
                if (i == 0) {
                    um8Var.G(uRLSpan, view);
                } else if (i == 1) {
                    cn.g(url);
                    new d61(um8Var.C0.G0, cb3Var).k(false).j();
                }
            }
        };
        i01Var.O = charSequenceArr;
        i01Var.N = onClickListener;
        i01Var.J0 = new n1(adbVar, (byte) 29);
        i01Var.F(l8c.u0(l8c.b5, cb3Var));
        ((cwb) jn8Var.u1).h(i01Var);
    }

    @Override // xqb
    public final void I(sqb sqbVar) {
        if (sqbVar == null) {
            return;
        }
        final TLRPC.Document document = sqbVar.g;
        final byte b = 1;
        jn8 jn8Var = this.C0;
        lwb lwbVar = this.A0;
        final cb3 cb3Var = this.B0;
        if (document != null) {
            g76 I = g76.I(lwbVar.w, cb3Var, jn8Var.o0);
            I.i = (byte) 3;
            I.d0(-cn.M(8.0f), 0.0f);
            final byte b2 = 0;
            I.l(R.drawable.msg_saved, xo6.M0(2131744172, null), new Runnable(this) { // from class: rm8
                public final /* synthetic */ um8 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b3 = b2;
                    cb3 cb3Var2 = cb3Var;
                    TLRPC.Document document2 = document;
                    um8 um8Var = this.b;
                    switch (b3) {
                        case 0:
                            jn8 jn8Var2 = um8Var.C0;
                            eqa B = eqa.B(jn8Var2.g2);
                            TLRPC.TL_document tL_document = (TLRPC.TL_document) document2;
                            long e = hwc.h(jn8Var2.g2).e();
                            in8 in8Var = jn8Var2.s1;
                            B.q0(cqa.f(tL_document, null, null, e, null, null, null, null, null, null, false, 0, 0, 0, in8Var != null ? in8Var.a : null, null, false));
                            new d61(jn8Var2.G0, cb3Var2).Q(R.raw.saved_messages, 36, cn.R2(xo6.M0(2131744171, null), -1, 2, new wd((byte) 15), null)).k(true);
                            break;
                        default:
                            jn8 jn8Var3 = um8Var.C0;
                            TLMethod_account_saveMusic tLMethod_account_saveMusic = new TLMethod_account_saveMusic();
                            TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
                            tLMethod_account_saveMusic.id = tL_inputDocument;
                            tL_inputDocument.id = document2.id;
                            tL_inputDocument.access_hash = document2.access_hash;
                            tL_inputDocument.file_reference = document2.file_reference;
                            if (MediaController.x().U0 != null && MediaController.x().U0.b == hwc.h(jn8Var3.g2).e()) {
                                kq7 kq7Var = MediaController.x().U0;
                                kq7Var.c.add(0, kq7Var.d(document2));
                                kq7Var.e();
                            }
                            ConnectionsManager.getInstance(jn8Var3.g2).sendRequest(tLMethod_account_saveMusic, null);
                            new d61(jn8Var3.G0, cb3Var2).Q(R.raw.ic_save_to_music, 36, xo6.M0(2131744173, null)).k(true);
                            break;
                    }
                }
            }, document instanceof TLRPC.TL_document);
            I.b(R.drawable.msg_tone_add, xo6.M0(2131744174, null), new Runnable(this) { // from class: rm8
                public final /* synthetic */ um8 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b3 = b;
                    cb3 cb3Var2 = cb3Var;
                    TLRPC.Document document2 = document;
                    um8 um8Var = this.b;
                    switch (b3) {
                        case 0:
                            jn8 jn8Var2 = um8Var.C0;
                            eqa B = eqa.B(jn8Var2.g2);
                            TLRPC.TL_document tL_document = (TLRPC.TL_document) document2;
                            long e = hwc.h(jn8Var2.g2).e();
                            in8 in8Var = jn8Var2.s1;
                            B.q0(cqa.f(tL_document, null, null, e, null, null, null, null, null, null, false, 0, 0, 0, in8Var != null ? in8Var.a : null, null, false));
                            new d61(jn8Var2.G0, cb3Var2).Q(R.raw.saved_messages, 36, cn.R2(xo6.M0(2131744171, null), -1, 2, new wd((byte) 15), null)).k(true);
                            break;
                        default:
                            jn8 jn8Var3 = um8Var.C0;
                            TLMethod_account_saveMusic tLMethod_account_saveMusic = new TLMethod_account_saveMusic();
                            TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
                            tLMethod_account_saveMusic.id = tL_inputDocument;
                            tL_inputDocument.id = document2.id;
                            tL_inputDocument.access_hash = document2.access_hash;
                            tL_inputDocument.file_reference = document2.file_reference;
                            if (MediaController.x().U0 != null && MediaController.x().U0.b == hwc.h(jn8Var3.g2).e()) {
                                kq7 kq7Var = MediaController.x().U0;
                                kq7Var.c.add(0, kq7Var.d(document2));
                                kq7Var.e();
                            }
                            ConnectionsManager.getInstance(jn8Var3.g2).sendRequest(tLMethod_account_saveMusic, null);
                            new d61(jn8Var3.G0, cb3Var2).Q(R.raw.ic_save_to_music, 36, xo6.M0(2131744173, null)).k(true);
                            break;
                    }
                }
            }, false);
            I.c0();
            return;
        }
        if (sqbVar.e && sqbVar.b != null && sqbVar.d != null) {
            Bundle bundle = new Bundle();
            long longValue = sqbVar.b.longValue();
            Long l = sqbVar.b;
            if (longValue >= 0) {
                bundle.putLong("user_id", l.longValue());
            } else {
                bundle.putLong("chat_id", -l.longValue());
            }
            bundle.putInt("message_id", sqbVar.d.intValue());
            lwbVar.L(new yx1(bundle));
            return;
        }
        if (sqbVar.b == null || sqbVar.c == null) {
            w51 Q = new d61(jn8Var.G0, cb3Var).Q(R.raw.error, 36, xo6.M0(2131744111, null));
            Q.a = 3;
            Q.k(true);
        } else {
            pq7.v1(jn8Var.g2).R1().f0(sqbVar.c.intValue(), sqbVar.b.longValue(), new gx0((Object) this, (Object) sqbVar, (Object) lwbVar, (Object) cb3Var, (byte) 15));
        }
    }

    public final void M(int i, String str, CharacterStyle characterStyle, boolean z) {
        c7c c7cVar;
        if (z || cn.H3(str)) {
            cb3 cb3Var = this.B0;
            lwb lwbVar = this.A0;
            if (i == 0 || i == 2) {
                el.o0(lwbVar.f, str, true, true, true, (!(characterStyle instanceof ntc) || (c7cVar = ((ntc) characterStyle).a) == null || (c7cVar.a & 1024) == 0) ? false : true, null, null, cb3Var);
                return;
            } else {
                if (i == 1) {
                    el.o0(lwbVar.f, str, true, true, false, false, null, null, cb3Var);
                    return;
                }
                return;
            }
        }
        if (i == 0) {
            m31.s(getContext(), Uri.parse(str), true, true, null);
        } else if (i == 1) {
            m31.s(getContext(), Uri.parse(str), false, false, null);
        } else if (i == 2) {
            m31.s(getContext(), Uri.parse(str), false, true, null);
        }
    }
}
