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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class ul8 extends ypb {
    public final /* synthetic */ nvb A0;
    public final /* synthetic */ ab3 B0;
    public final /* synthetic */ jm8 C0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ul8(jm8 jm8Var, Context context, ab3 ab3Var, nvb nvbVar, ab3 ab3Var2) {
        super(context, ab3Var);
        this.C0 = jm8Var;
        this.A0 = nvbVar;
        this.B0 = ab3Var2;
    }

    @Override // ypb
    public final void F(co coVar) {
        if (coVar != null) {
            jm8 jm8Var = this.C0;
            if (jm8Var.u1 != null) {
                TLRPC.Document document = coVar.document;
                if (document == null) {
                    document = rn.e(jm8Var.g2, coVar.documentId);
                }
                if (document != null) {
                    ql8 ql8Var = jm8Var.G0;
                    ab3 ab3Var = this.B0;
                    u51 h = new b61(ql8Var, ab3Var).h(document, 2, new z08((Object) this, (Object) this.A0, (Object) ab3Var, (byte) 2));
                    if (h != null) {
                        h.a = 1;
                        h.k(true);
                    }
                }
            }
        }
    }

    @Override // ypb
    public final void G(CharacterStyle characterStyle, View view) {
        nvb nvbVar = this.A0;
        e eVar = nvbVar.f;
        boolean z = characterStyle instanceof fsc;
        jm8 jm8Var = this.C0;
        if (z) {
            TLRPC.User b2 = cq7.w1(jm8Var.g2).b2(Utilities.A(((fsc) characterStyle).getURL()));
            if (b2 != null) {
                cq7.w1(jm8Var.g2).O3(b2, null, eVar, 0);
                return;
            }
            return;
        }
        if (!(characterStyle instanceof csc)) {
            if (characterStyle instanceof URLSpan) {
                M(2, ((URLSpan) characterStyle).getURL(), characterStyle, characterStyle instanceof esc);
                return;
            }
            if (characterStyle instanceof bsc) {
                ((bsc) characterStyle).a();
                new b61(jm8Var.G0, this.B0).i(uo6.M0(2131743643, null)).j();
                return;
            } else {
                if (characterStyle instanceof ClickableSpan) {
                    ((ClickableSpan) characterStyle).onClick(view);
                    return;
                }
                return;
            }
        }
        String url = ((csc) characterStyle).getURL();
        if (url != null && (url.startsWith("#") || url.startsWith("$"))) {
            if (url.contains("@")) {
                nvbVar.L(new br5(url, null));
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 3);
            bundle.putString("hashtag", url);
            nvbVar.L(new qz6(bundle, null));
            return;
        }
        String c = k31.c(url);
        if (c == null) {
            M(0, url, characterStyle, false);
            return;
        }
        String lowerCase = c.toLowerCase();
        if (url.startsWith("@")) {
            cq7.w1(jm8Var.g2).N3(lowerCase, eVar, 0, null);
        } else {
            M(0, url, characterStyle, false);
        }
    }

    @Override // ypb
    public final void H(final URLSpan uRLSpan, final View view, gab gabVar) {
        String str;
        final String url = uRLSpan.getURL();
        String url2 = uRLSpan.getURL();
        try {
            try {
                Uri parse = Uri.parse(url2);
                url2 = k31.x(parse, null, null, k31.a(parse.getHost()), null);
            } catch (Exception e) {
                rk4.g(e, false);
            }
            str = URLDecoder.decode(url2.replaceAll("\\+", "%2b"), "UTF-8");
        } catch (Exception e2) {
            rk4.g(e2, true);
            str = url2;
        }
        try {
            performHapticFeedback(0, 1);
        } catch (Exception unused) {
        }
        Context context = getContext();
        final ab3 ab3Var = this.B0;
        h01 h01Var = new h01(1, (z6c) ab3Var, context, false);
        h01Var.E();
        h01Var.R = str;
        h01Var.S = false;
        h01Var.T = true;
        jm8 jm8Var = this.C0;
        im8 im8Var = jm8Var.s1;
        CharSequence[] charSequenceArr = (im8Var == null || im8Var.a()) ? new CharSequence[]{uo6.M0(2131747382, null), uo6.M0(2131751690, null)} : new CharSequence[]{uo6.M0(2131747382, null)};
        DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() { // from class: sl8
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                ul8 ul8Var = ul8.this;
                if (i == 0) {
                    ul8Var.G(uRLSpan, view);
                } else if (i == 1) {
                    cn.g(url);
                    new b61(ul8Var.C0.G0, ab3Var).k(false).j();
                }
            }
        };
        h01Var.O = charSequenceArr;
        h01Var.N = onClickListener;
        h01Var.J0 = new n1(gabVar, (byte) 29);
        h01Var.F(d7c.u0(d7c.b5, ab3Var));
        ((evb) jm8Var.u1).h(h01Var);
    }

    @Override // ypb
    public final void I(tpb tpbVar) {
        if (tpbVar == null) {
            return;
        }
        final TLRPC.Document document = tpbVar.g;
        final byte b = 1;
        jm8 jm8Var = this.C0;
        nvb nvbVar = this.A0;
        final ab3 ab3Var = this.B0;
        if (document != null) {
            d76 I = d76.I(nvbVar.w, ab3Var, jm8Var.o0);
            I.i = (byte) 3;
            I.d0(-cn.M(8.0f), 0.0f);
            final byte b2 = 0;
            I.l(R.drawable.msg_saved, uo6.M0(2131744175, null), new Runnable(this) { // from class: rl8
                public final /* synthetic */ ul8 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b3 = b2;
                    ab3 ab3Var2 = ab3Var;
                    TLRPC.Document document2 = document;
                    ul8 ul8Var = this.b;
                    switch (b3) {
                        case 0:
                            jm8 jm8Var2 = ul8Var.C0;
                            epa B = epa.B(jm8Var2.g2);
                            TLRPC.TL_document tL_document = (TLRPC.TL_document) document2;
                            long e = yuc.h(jm8Var2.g2).e();
                            im8 im8Var = jm8Var2.s1;
                            B.q0(cpa.f(tL_document, null, null, e, null, null, null, null, null, null, false, 0, 0, 0, im8Var != null ? im8Var.a : null, null, false));
                            new b61(jm8Var2.G0, ab3Var2).Q(R.raw.saved_messages, 36, cn.R2(uo6.M0(2131744174, null), -1, 2, new wd((byte) 15), null)).k(true);
                            break;
                        default:
                            jm8 jm8Var3 = ul8Var.C0;
                            TLMethod_account_saveMusic tLMethod_account_saveMusic = new TLMethod_account_saveMusic();
                            TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
                            tLMethod_account_saveMusic.id = tL_inputDocument;
                            tL_inputDocument.id = document2.id;
                            tL_inputDocument.access_hash = document2.access_hash;
                            tL_inputDocument.file_reference = document2.file_reference;
                            if (MediaController.x().U0 != null && MediaController.x().U0.b == yuc.h(jm8Var3.g2).e()) {
                                xp7 xp7Var = MediaController.x().U0;
                                xp7Var.c.add(0, xp7Var.d(document2));
                                xp7Var.e();
                            }
                            ConnectionsManager.getInstance(jm8Var3.g2).sendRequest(tLMethod_account_saveMusic, null);
                            new b61(jm8Var3.G0, ab3Var2).Q(R.raw.ic_save_to_music, 36, uo6.M0(2131744176, null)).k(true);
                            break;
                    }
                }
            }, document instanceof TLRPC.TL_document);
            I.b(R.drawable.msg_tone_add, uo6.M0(2131744177, null), new Runnable(this) { // from class: rl8
                public final /* synthetic */ ul8 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b3 = b;
                    ab3 ab3Var2 = ab3Var;
                    TLRPC.Document document2 = document;
                    ul8 ul8Var = this.b;
                    switch (b3) {
                        case 0:
                            jm8 jm8Var2 = ul8Var.C0;
                            epa B = epa.B(jm8Var2.g2);
                            TLRPC.TL_document tL_document = (TLRPC.TL_document) document2;
                            long e = yuc.h(jm8Var2.g2).e();
                            im8 im8Var = jm8Var2.s1;
                            B.q0(cpa.f(tL_document, null, null, e, null, null, null, null, null, null, false, 0, 0, 0, im8Var != null ? im8Var.a : null, null, false));
                            new b61(jm8Var2.G0, ab3Var2).Q(R.raw.saved_messages, 36, cn.R2(uo6.M0(2131744174, null), -1, 2, new wd((byte) 15), null)).k(true);
                            break;
                        default:
                            jm8 jm8Var3 = ul8Var.C0;
                            TLMethod_account_saveMusic tLMethod_account_saveMusic = new TLMethod_account_saveMusic();
                            TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
                            tLMethod_account_saveMusic.id = tL_inputDocument;
                            tL_inputDocument.id = document2.id;
                            tL_inputDocument.access_hash = document2.access_hash;
                            tL_inputDocument.file_reference = document2.file_reference;
                            if (MediaController.x().U0 != null && MediaController.x().U0.b == yuc.h(jm8Var3.g2).e()) {
                                xp7 xp7Var = MediaController.x().U0;
                                xp7Var.c.add(0, xp7Var.d(document2));
                                xp7Var.e();
                            }
                            ConnectionsManager.getInstance(jm8Var3.g2).sendRequest(tLMethod_account_saveMusic, null);
                            new b61(jm8Var3.G0, ab3Var2).Q(R.raw.ic_save_to_music, 36, uo6.M0(2131744176, null)).k(true);
                            break;
                    }
                }
            }, false);
            I.c0();
            return;
        }
        if (tpbVar.e && tpbVar.b != null && tpbVar.d != null) {
            Bundle bundle = new Bundle();
            long longValue = tpbVar.b.longValue();
            Long l = tpbVar.b;
            if (longValue >= 0) {
                bundle.putLong("user_id", l.longValue());
            } else {
                bundle.putLong("chat_id", -l.longValue());
            }
            bundle.putInt("message_id", tpbVar.d.intValue());
            nvbVar.L(new wx1(bundle));
            return;
        }
        if (tpbVar.b == null || tpbVar.c == null) {
            u51 Q = new b61(jm8Var.G0, ab3Var).Q(R.raw.error, 36, uo6.M0(2131744114, null));
            Q.a = 3;
            Q.k(true);
        } else {
            cq7.w1(jm8Var.g2).S1().f0(tpbVar.c.intValue(), tpbVar.b.longValue(), new fx0((Object) this, (Object) tpbVar, (Object) nvbVar, (Object) ab3Var, (byte) 15));
        }
    }

    public final void M(int i, String str, CharacterStyle characterStyle, boolean z) {
        v5c v5cVar;
        if (z || cn.H3(str)) {
            ab3 ab3Var = this.B0;
            nvb nvbVar = this.A0;
            if (i == 0 || i == 2) {
                el.o0(nvbVar.f, str, true, true, true, (!(characterStyle instanceof esc) || (v5cVar = ((esc) characterStyle).a) == null || (v5cVar.a & 1024) == 0) ? false : true, null, null, ab3Var);
                return;
            } else {
                if (i == 1) {
                    el.o0(nvbVar.f, str, true, true, false, false, null, null, ab3Var);
                    return;
                }
                return;
            }
        }
        if (i == 0) {
            k31.s(getContext(), Uri.parse(str), true, true, null);
        } else if (i == 1) {
            k31.s(getContext(), Uri.parse(str), false, false, null);
        } else if (i == 2) {
            k31.s(getContext(), Uri.parse(str), false, true, null);
        }
    }
}
