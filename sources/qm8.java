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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class qm8 extends qqb {
    public final /* synthetic */ ewb A0;
    public final /* synthetic */ ua3 B0;
    public final /* synthetic */ fn8 C0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qm8(fn8 fn8Var, Context context, ua3 ua3Var, ewb ewbVar, ua3 ua3Var2) {
        super(context, ua3Var);
        this.C0 = fn8Var;
        this.A0 = ewbVar;
        this.B0 = ua3Var2;
    }

    @Override // qqb
    public final void F(ao aoVar) {
        if (aoVar != null) {
            fn8 fn8Var = this.C0;
            if (fn8Var.u1 != null) {
                TLRPC.Document document = aoVar.document;
                if (document == null) {
                    document = pn.e(fn8Var.g2, aoVar.documentId);
                }
                if (document != null) {
                    mm8 mm8Var = fn8Var.G0;
                    ua3 ua3Var = this.B0;
                    q51 h = new x51(mm8Var, ua3Var).h(document, 2, new mn7((Object) this, (Object) this.A0, (Object) ua3Var, (byte) 3));
                    if (h != null) {
                        h.a = 1;
                        h.k(true);
                    }
                }
            }
        }
    }

    @Override // qqb
    public final void G(CharacterStyle characterStyle, View view) {
        ewb ewbVar = this.A0;
        e eVar = ewbVar.f;
        boolean z = characterStyle instanceof sce;
        fn8 fn8Var = this.C0;
        if (z) {
            TLRPC.User b2 = kq7.w1(fn8Var.g2).b2(Utilities.A(((sce) characterStyle).getURL()));
            if (b2 != null) {
                kq7.w1(fn8Var.g2).P3(b2, null, eVar, 0);
                return;
            }
            return;
        }
        if (!(characterStyle instanceof pce)) {
            if (characterStyle instanceof URLSpan) {
                M(2, ((URLSpan) characterStyle).getURL(), characterStyle, characterStyle instanceof rce);
                return;
            }
            if (characterStyle instanceof oce) {
                ((oce) characterStyle).a();
                new x51(fn8Var.G0, this.B0).i(qo6.M0(2131743643, null)).j();
                return;
            } else {
                if (characterStyle instanceof ClickableSpan) {
                    ((ClickableSpan) characterStyle).onClick(view);
                    return;
                }
                return;
            }
        }
        String url = ((pce) characterStyle).getURL();
        if (url != null && (url.startsWith("#") || url.startsWith("$"))) {
            if (url.contains("@")) {
                ewbVar.L(new wq5(url, null));
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 3);
            bundle.putString("hashtag", url);
            ewbVar.L(new xz6(bundle, null));
            return;
        }
        String c = g31.c(url);
        if (c == null) {
            M(0, url, characterStyle, false);
            return;
        }
        String lowerCase = c.toLowerCase();
        if (url.startsWith("@")) {
            kq7.w1(fn8Var.g2).O3(lowerCase, eVar, 0, null);
        } else {
            M(0, url, characterStyle, false);
        }
    }

    @Override // qqb
    public final void H(final URLSpan uRLSpan, final View view, tcb tcbVar) {
        String str;
        final String url = uRLSpan.getURL();
        String url2 = uRLSpan.getURL();
        try {
            try {
                Uri parse = Uri.parse(url2);
                url2 = g31.x(parse, null, null, g31.a(parse.getHost()), null);
            } catch (Exception e) {
                mk4.g(e, false);
            }
            str = URLDecoder.decode(url2.replaceAll("\\+", "%2b"), "UTF-8");
        } catch (Exception e2) {
            mk4.g(e2, true);
            str = url2;
        }
        try {
            performHapticFeedback(0, 1);
        } catch (Exception unused) {
        }
        Context context = getContext();
        final ua3 ua3Var = this.B0;
        d01 d01Var = new d01(1, (krd) ua3Var, context, false);
        d01Var.D();
        d01Var.R = str;
        d01Var.S = false;
        d01Var.T = true;
        fn8 fn8Var = this.C0;
        en8 en8Var = fn8Var.s1;
        CharSequence[] charSequenceArr = (en8Var == null || en8Var.a()) ? new CharSequence[]{qo6.M0(2131747382, null), qo6.M0(2131751690, null)} : new CharSequence[]{qo6.M0(2131747382, null)};
        DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() { // from class: om8
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                qm8 qm8Var = qm8.this;
                if (i == 0) {
                    qm8Var.G(uRLSpan, view);
                } else if (i == 1) {
                    an.g(url);
                    new x51(qm8Var.C0.G0, ua3Var).k(false).j();
                }
            }
        };
        d01Var.O = charSequenceArr;
        d01Var.N = onClickListener;
        d01Var.J0 = new n1(tcbVar, (byte) 29);
        d01Var.E(ord.u0(ord.b5, ua3Var));
        ((vvb) fn8Var.u1).h(d01Var);
    }

    @Override // qqb
    public final void I(lqb lqbVar) {
        if (lqbVar == null) {
            return;
        }
        final TLRPC.Document document = lqbVar.g;
        final byte b = 1;
        fn8 fn8Var = this.C0;
        ewb ewbVar = this.A0;
        final ua3 ua3Var = this.B0;
        if (document != null) {
            y66 I = y66.I(ewbVar.w, ua3Var, fn8Var.o0);
            I.i = (byte) 3;
            I.d0(-an.M(8.0f), 0.0f);
            final byte b2 = 0;
            I.l(R.drawable.msg_saved, qo6.M0(2131744175, null), new Runnable(this) { // from class: nm8
                public final /* synthetic */ qm8 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b3 = b2;
                    ua3 ua3Var2 = ua3Var;
                    TLRPC.Document document2 = document;
                    qm8 qm8Var = this.b;
                    switch (b3) {
                        case 0:
                            fn8 fn8Var2 = qm8Var.C0;
                            wpa B = wpa.B(fn8Var2.g2);
                            TLRPC.TL_document tL_document = (TLRPC.TL_document) document2;
                            long e = mfe.h(fn8Var2.g2).e();
                            en8 en8Var = fn8Var2.s1;
                            B.q0(upa.f(tL_document, null, null, e, null, null, null, null, null, null, false, 0, 0, 0, en8Var != null ? en8Var.a : null, null, false));
                            new x51(fn8Var2.G0, ua3Var2).Q(R.raw.saved_messages, 36, an.S2(qo6.M0(2131744174, null), -1, 2, new wd((byte) 15), null)).k(true);
                            break;
                        default:
                            fn8 fn8Var3 = qm8Var.C0;
                            wtc wtcVar = new wtc();
                            TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
                            wtcVar.id = tL_inputDocument;
                            tL_inputDocument.id = document2.id;
                            tL_inputDocument.access_hash = document2.access_hash;
                            tL_inputDocument.file_reference = document2.file_reference;
                            if (MediaController.x().U0 != null && MediaController.x().U0.b == mfe.h(fn8Var3.g2).e()) {
                                fq7 fq7Var = MediaController.x().U0;
                                fq7Var.c.add(0, fq7Var.d(document2));
                                fq7Var.e();
                            }
                            ConnectionsManager.getInstance(fn8Var3.g2).sendRequest(wtcVar, null);
                            new x51(fn8Var3.G0, ua3Var2).Q(R.raw.ic_save_to_music, 36, qo6.M0(2131744176, null)).k(true);
                            break;
                    }
                }
            }, document instanceof TLRPC.TL_document);
            I.b(R.drawable.msg_tone_add, qo6.M0(2131744177, null), new Runnable(this) { // from class: nm8
                public final /* synthetic */ qm8 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b3 = b;
                    ua3 ua3Var2 = ua3Var;
                    TLRPC.Document document2 = document;
                    qm8 qm8Var = this.b;
                    switch (b3) {
                        case 0:
                            fn8 fn8Var2 = qm8Var.C0;
                            wpa B = wpa.B(fn8Var2.g2);
                            TLRPC.TL_document tL_document = (TLRPC.TL_document) document2;
                            long e = mfe.h(fn8Var2.g2).e();
                            en8 en8Var = fn8Var2.s1;
                            B.q0(upa.f(tL_document, null, null, e, null, null, null, null, null, null, false, 0, 0, 0, en8Var != null ? en8Var.a : null, null, false));
                            new x51(fn8Var2.G0, ua3Var2).Q(R.raw.saved_messages, 36, an.S2(qo6.M0(2131744174, null), -1, 2, new wd((byte) 15), null)).k(true);
                            break;
                        default:
                            fn8 fn8Var3 = qm8Var.C0;
                            wtc wtcVar = new wtc();
                            TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
                            wtcVar.id = tL_inputDocument;
                            tL_inputDocument.id = document2.id;
                            tL_inputDocument.access_hash = document2.access_hash;
                            tL_inputDocument.file_reference = document2.file_reference;
                            if (MediaController.x().U0 != null && MediaController.x().U0.b == mfe.h(fn8Var3.g2).e()) {
                                fq7 fq7Var = MediaController.x().U0;
                                fq7Var.c.add(0, fq7Var.d(document2));
                                fq7Var.e();
                            }
                            ConnectionsManager.getInstance(fn8Var3.g2).sendRequest(wtcVar, null);
                            new x51(fn8Var3.G0, ua3Var2).Q(R.raw.ic_save_to_music, 36, qo6.M0(2131744176, null)).k(true);
                            break;
                    }
                }
            }, false);
            I.c0();
            return;
        }
        if (lqbVar.e && lqbVar.b != null && lqbVar.d != null) {
            Bundle bundle = new Bundle();
            long longValue = lqbVar.b.longValue();
            Long l = lqbVar.b;
            if (longValue >= 0) {
                bundle.putLong("user_id", l.longValue());
            } else {
                bundle.putLong("chat_id", -l.longValue());
            }
            bundle.putInt("message_id", lqbVar.d.intValue());
            ewbVar.L(new rx1(bundle));
            return;
        }
        if (lqbVar.b == null || lqbVar.c == null) {
            q51 Q = new x51(fn8Var.G0, ua3Var).Q(R.raw.error, 36, qo6.M0(2131744114, null));
            Q.a = 3;
            Q.k(true);
        } else {
            kq7.w1(fn8Var.g2).S1().f0(lqbVar.c.intValue(), lqbVar.b.longValue(), new bx0((Object) this, (Object) lqbVar, (Object) ewbVar, (Object) ua3Var, (byte) 15));
        }
    }

    public final void M(int i, String str, CharacterStyle characterStyle, boolean z) {
        gqd gqdVar;
        if (z || an.I3(str)) {
            ua3 ua3Var = this.B0;
            ewb ewbVar = this.A0;
            if (i == 0 || i == 2) {
                dl.o0(ewbVar.f, str, true, true, true, (!(characterStyle instanceof rce) || (gqdVar = ((rce) characterStyle).a) == null || (gqdVar.a & 1024) == 0) ? false : true, null, null, ua3Var);
                return;
            } else {
                if (i == 1) {
                    dl.o0(ewbVar.f, str, true, true, false, false, null, null, ua3Var);
                    return;
                }
                return;
            }
        }
        if (i == 0) {
            g31.s(getContext(), Uri.parse(str), true, true, null);
        } else if (i == 1) {
            g31.s(getContext(), Uri.parse(str), false, false, null);
        } else if (i == 2) {
            g31.s(getContext(), Uri.parse(str), false, true, null);
        }
    }
}
