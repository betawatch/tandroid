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
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class il8 extends zob {
    public final /* synthetic */ kub A0;
    public final /* synthetic */ y93 B0;
    public final /* synthetic */ xl8 C0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public il8(xl8 xl8Var, Context context, y93 y93Var, kub kubVar, y93 y93Var2) {
        super(context, y93Var);
        this.C0 = xl8Var;
        this.A0 = kubVar;
        this.B0 = y93Var2;
    }

    @Override // zob
    public final void F(cn cnVar) {
        if (cnVar != null) {
            xl8 xl8Var = this.C0;
            if (xl8Var.u1 != null) {
                TLRPC.Document document = cnVar.document;
                if (document == null) {
                    document = rm.e(xl8Var.g2, cnVar.documentId);
                }
                if (document != null) {
                    el8 el8Var = xl8Var.G0;
                    y93 y93Var = this.B0;
                    w41 h = new d51(el8Var, y93Var).h(document, 2, new a08((Object) this, (Object) this.A0, (Object) y93Var, (byte) 2));
                    if (h != null) {
                        h.a = 1;
                        h.k(true);
                    }
                }
            }
        }
    }

    @Override // zob
    public final void G(CharacterStyle characterStyle, View view) {
        kub kubVar = this.A0;
        e eVar = kubVar.f;
        boolean z = characterStyle instanceof grc;
        xl8 xl8Var = this.C0;
        if (z) {
            TLRPC.User X1 = ep7.s1(xl8Var.g2).X1(Utilities.A(((grc) characterStyle).getURL()));
            if (X1 != null) {
                ep7.s1(xl8Var.g2).J3(X1, null, eVar, 0);
                return;
            }
            return;
        }
        if (!(characterStyle instanceof drc)) {
            if (characterStyle instanceof URLSpan) {
                M(2, ((URLSpan) characterStyle).getURL(), characterStyle, characterStyle instanceof frc);
                return;
            }
            if (characterStyle instanceof crc) {
                ((crc) characterStyle).a();
                new d51(xl8Var.G0, this.B0).i(on6.M0(2131743714, null)).j();
                return;
            } else {
                if (characterStyle instanceof ClickableSpan) {
                    ((ClickableSpan) characterStyle).onClick(view);
                    return;
                }
                return;
            }
        }
        String url = ((drc) characterStyle).getURL();
        if (url != null && (url.startsWith("#") || url.startsWith("$"))) {
            if (url.contains("@")) {
                kubVar.L(new yp5(url, null));
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 3);
            bundle.putString("hashtag", url);
            kubVar.L(new uy6(bundle, null));
            return;
        }
        String c = l21.c(url);
        if (c == null) {
            M(0, url, characterStyle, false);
            return;
        }
        String lowerCase = c.toLowerCase();
        if (url.startsWith("@")) {
            ep7.s1(xl8Var.g2).I3(lowerCase, eVar, 0, null);
        } else {
            M(0, url, characterStyle, false);
        }
    }

    @Override // zob
    public final void H(final URLSpan uRLSpan, final View view, ibb ibbVar) {
        String str;
        final String url = uRLSpan.getURL();
        String url2 = uRLSpan.getURL();
        try {
            try {
                Uri parse = Uri.parse(url2);
                url2 = l21.x(parse, null, null, l21.a(parse.getHost()), null);
            } catch (Exception e) {
                pj4.g(e, false);
            }
            str = URLDecoder.decode(url2.replaceAll("\\+", "%2b"), "UTF-8");
        } catch (Exception e2) {
            pj4.g(e2, true);
            str = url2;
        }
        try {
            performHapticFeedback(0, 1);
        } catch (Exception unused) {
        }
        Context context = getContext();
        final y93 y93Var = this.B0;
        jz0 jz0Var = new jz0(1, (f6c) y93Var, context, false);
        jz0Var.D();
        jz0Var.R = str;
        jz0Var.S = false;
        jz0Var.T = true;
        xl8 xl8Var = this.C0;
        wl8 wl8Var = xl8Var.s1;
        CharSequence[] charSequenceArr = (wl8Var == null || wl8Var.a()) ? new CharSequence[]{on6.M0(2131747423, null), on6.M0(2131751726, null)} : new CharSequence[]{on6.M0(2131747423, null)};
        DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() { // from class: gl8
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                il8 il8Var = il8.this;
                if (i == 0) {
                    il8Var.G(uRLSpan, view);
                } else if (i == 1) {
                    cm.g(url);
                    new d51(il8Var.C0.G0, y93Var).k(false).j();
                }
            }
        };
        jz0Var.O = charSequenceArr;
        jz0Var.N = onClickListener;
        jz0Var.J0 = new n1(ibbVar, (byte) 29);
        jz0Var.E(j6c.u0(j6c.b5, y93Var));
        ((bub) xl8Var.u1).h(jz0Var);
    }

    @Override // zob
    public final void I(uob uobVar) {
        if (uobVar == null) {
            return;
        }
        final TLRPC.Document document = uobVar.g;
        final byte b = 1;
        xl8 xl8Var = this.C0;
        kub kubVar = this.A0;
        final y93 y93Var = this.B0;
        if (document != null) {
            y56 I = y56.I(kubVar.w, y93Var, xl8Var.o0);
            I.i = (byte) 3;
            I.d0(-cm.M(8.0f), 0.0f);
            final byte b2 = 0;
            I.l(R.drawable.msg_saved, on6.M0(2131744246, null), new Runnable(this) { // from class: fl8
                public final /* synthetic */ il8 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b3 = b2;
                    y93 y93Var2 = y93Var;
                    TLRPC.Document document2 = document;
                    il8 il8Var = this.b;
                    switch (b3) {
                        case 0:
                            xl8 xl8Var2 = il8Var.C0;
                            noa B = noa.B(xl8Var2.g2);
                            TLRPC.TL_document tL_document = (TLRPC.TL_document) document2;
                            long e = ztc.h(xl8Var2.g2).e();
                            wl8 wl8Var = xl8Var2.s1;
                            B.q0(loa.f(tL_document, null, null, e, null, null, null, null, null, null, false, 0, 0, 0, wl8Var != null ? wl8Var.a : null, null, false));
                            new d51(xl8Var2.G0, y93Var2).Q(R.raw.saved_messages, 36, cm.Q2(on6.M0(2131744245, null), -1, 2, new vc((byte) 15), null)).k(true);
                            break;
                        default:
                            xl8 xl8Var3 = il8Var.C0;
                            TLRPC.TL_account_saveMusic tL_account_saveMusic = new TLRPC.TL_account_saveMusic();
                            TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
                            tL_account_saveMusic.id = tL_inputDocument;
                            tL_inputDocument.id = document2.id;
                            tL_inputDocument.access_hash = document2.access_hash;
                            tL_inputDocument.file_reference = document2.file_reference;
                            if (MediaController.x().U0 != null && MediaController.x().U0.b == ztc.h(xl8Var3.g2).e()) {
                                zo7 zo7Var = MediaController.x().U0;
                                zo7Var.c.add(0, zo7Var.d(document2));
                                zo7Var.e();
                            }
                            ConnectionsManager.getInstance(xl8Var3.g2).sendRequest(tL_account_saveMusic, null);
                            new d51(xl8Var3.G0, y93Var2).Q(R.raw.ic_save_to_music, 36, on6.M0(2131744247, null)).k(true);
                            break;
                    }
                }
            }, document instanceof TLRPC.TL_document);
            I.b(R.drawable.msg_tone_add, on6.M0(2131744248, null), new Runnable(this) { // from class: fl8
                public final /* synthetic */ il8 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b3 = b;
                    y93 y93Var2 = y93Var;
                    TLRPC.Document document2 = document;
                    il8 il8Var = this.b;
                    switch (b3) {
                        case 0:
                            xl8 xl8Var2 = il8Var.C0;
                            noa B = noa.B(xl8Var2.g2);
                            TLRPC.TL_document tL_document = (TLRPC.TL_document) document2;
                            long e = ztc.h(xl8Var2.g2).e();
                            wl8 wl8Var = xl8Var2.s1;
                            B.q0(loa.f(tL_document, null, null, e, null, null, null, null, null, null, false, 0, 0, 0, wl8Var != null ? wl8Var.a : null, null, false));
                            new d51(xl8Var2.G0, y93Var2).Q(R.raw.saved_messages, 36, cm.Q2(on6.M0(2131744245, null), -1, 2, new vc((byte) 15), null)).k(true);
                            break;
                        default:
                            xl8 xl8Var3 = il8Var.C0;
                            TLRPC.TL_account_saveMusic tL_account_saveMusic = new TLRPC.TL_account_saveMusic();
                            TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
                            tL_account_saveMusic.id = tL_inputDocument;
                            tL_inputDocument.id = document2.id;
                            tL_inputDocument.access_hash = document2.access_hash;
                            tL_inputDocument.file_reference = document2.file_reference;
                            if (MediaController.x().U0 != null && MediaController.x().U0.b == ztc.h(xl8Var3.g2).e()) {
                                zo7 zo7Var = MediaController.x().U0;
                                zo7Var.c.add(0, zo7Var.d(document2));
                                zo7Var.e();
                            }
                            ConnectionsManager.getInstance(xl8Var3.g2).sendRequest(tL_account_saveMusic, null);
                            new d51(xl8Var3.G0, y93Var2).Q(R.raw.ic_save_to_music, 36, on6.M0(2131744247, null)).k(true);
                            break;
                    }
                }
            }, false);
            I.c0();
            return;
        }
        if (uobVar.e && uobVar.b != null && uobVar.d != null) {
            Bundle bundle = new Bundle();
            long longValue = uobVar.b.longValue();
            Long l = uobVar.b;
            if (longValue >= 0) {
                bundle.putLong("user_id", l.longValue());
            } else {
                bundle.putLong("chat_id", -l.longValue());
            }
            bundle.putInt("message_id", uobVar.d.intValue());
            kubVar.L(new zw1(bundle));
            return;
        }
        if (uobVar.b == null || uobVar.c == null) {
            w41 Q = new d51(xl8Var.G0, y93Var).Q(R.raw.error, 36, on6.M0(2131744185, null));
            Q.a = 3;
            Q.k(true);
        } else {
            ep7.s1(xl8Var.g2).O1().f0(uobVar.c.intValue(), uobVar.b.longValue(), new hw0((Object) this, (Object) uobVar, (Object) kubVar, (Object) y93Var, (byte) 15));
        }
    }

    public final void M(int i, String str, CharacterStyle characterStyle, boolean z) {
        a5c a5cVar;
        if (z || cm.G3(str)) {
            y93 y93Var = this.B0;
            kub kubVar = this.A0;
            if (i == 0 || i == 2) {
                ek.o0(kubVar.f, str, true, true, true, (!(characterStyle instanceof frc) || (a5cVar = ((frc) characterStyle).a) == null || (a5cVar.a & 1024) == 0) ? false : true, null, null, y93Var);
                return;
            } else {
                if (i == 1) {
                    ek.o0(kubVar.f, str, true, true, false, false, null, null, y93Var);
                    return;
                }
                return;
            }
        }
        if (i == 0) {
            l21.s(getContext(), Uri.parse(str), true, true, null);
        } else if (i == 1) {
            l21.s(getContext(), Uri.parse(str), false, false, null);
        } else if (i == 2) {
            l21.s(getContext(), Uri.parse(str), false, true, null);
        }
    }
}
