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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class oc8 extends zeb {
    public final /* synthetic */ dkb x0;
    public final /* synthetic */ b83 y0;
    public final /* synthetic */ dd8 z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oc8(dd8 dd8Var, Context context, b83 b83Var, dkb dkbVar, b83 b83Var2) {
        super(context, b83Var);
        this.z0 = dd8Var;
        this.x0 = dkbVar;
        this.y0 = b83Var2;
    }

    @Override // zeb
    public final void F(um umVar) {
        if (umVar != null) {
            dd8 dd8Var = this.z0;
            if (dd8Var.q1 != null) {
                TLRPC.Document document = umVar.document;
                if (document == null) {
                    document = jm.e(dd8Var.c2, umVar.documentId);
                }
                if (document != null) {
                    kc8 kc8Var = dd8Var.C0;
                    b83 b83Var = this.y0;
                    z31 h = new h41(kc8Var, b83Var).h(document, 2, new ds7((Object) this, (Object) this.x0, (Object) b83Var, (byte) 2));
                    if (h != null) {
                        h.a = 1;
                        h.k(true);
                    }
                }
            }
        }
    }

    @Override // zeb
    public final void G(CharacterStyle characterStyle, View view) {
        dkb dkbVar = this.x0;
        e eVar = dkbVar.f;
        boolean z = characterStyle instanceof fgc;
        dd8 dd8Var = this.z0;
        if (z) {
            TLRPC.User X1 = qh7.s1(dd8Var.c2).X1(Utilities.A(((fgc) characterStyle).getURL()));
            if (X1 != null) {
                qh7.s1(dd8Var.c2).J3(X1, null, eVar, 0);
                return;
            }
            return;
        }
        if (!(characterStyle instanceof cgc)) {
            if (characterStyle instanceof URLSpan) {
                M(2, ((URLSpan) characterStyle).getURL(), characterStyle, characterStyle instanceof egc);
                return;
            }
            if (characterStyle instanceof bgc) {
                ((bgc) characterStyle).a();
                new h41(dd8Var.C0, this.y0).i(fg6.M0(2131743789, null)).j();
                return;
            } else {
                if (characterStyle instanceof ClickableSpan) {
                    ((ClickableSpan) characterStyle).onClick(view);
                    return;
                }
                return;
            }
        }
        String url = ((cgc) characterStyle).getURL();
        if (url != null && (url.startsWith("#") || url.startsWith("$"))) {
            if (url.contains("@")) {
                dkbVar.L(new dj5(url, null));
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 3);
            bundle.putString("hashtag", url);
            dkbVar.L(new vq6(bundle, null));
            return;
        }
        String c = q11.c(url);
        if (c == null) {
            M(0, url, characterStyle, false);
            return;
        }
        String lowerCase = c.toLowerCase();
        if (url.startsWith("@")) {
            qh7.s1(dd8Var.c2).I3(lowerCase, eVar, 0, null);
        } else {
            M(0, url, characterStyle, false);
        }
    }

    @Override // zeb
    public final void H(final URLSpan uRLSpan, final View view, rcb rcbVar) {
        String str;
        final String url = uRLSpan.getURL();
        String url2 = uRLSpan.getURL();
        try {
            try {
                Uri parse = Uri.parse(url2);
                url2 = q11.x(parse, null, null, q11.a(parse.getHost()), null);
            } catch (Exception e) {
                if4.g(e, false);
            }
            str = URLDecoder.decode(url2.replaceAll("\\+", "%2b"), "UTF-8");
        } catch (Exception e2) {
            if4.g(e2, true);
            str = url2;
        }
        try {
            performHapticFeedback(0, 1);
        } catch (Exception unused) {
        }
        Context context = getContext();
        final b83 b83Var = this.y0;
        qy0 qy0Var = new qy0(1, (nvb) b83Var, context, false);
        qy0Var.F();
        qy0Var.O = str;
        qy0Var.P = false;
        qy0Var.Q = true;
        dd8 dd8Var = this.z0;
        cd8 cd8Var = dd8Var.o1;
        CharSequence[] charSequenceArr = (cd8Var == null || cd8Var.a()) ? new CharSequence[]{fg6.M0(2131747492, null), fg6.M0(2131751725, null)} : new CharSequence[]{fg6.M0(2131747492, null)};
        DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() { // from class: mc8
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                oc8 oc8Var = oc8.this;
                if (i == 0) {
                    oc8Var.G(uRLSpan, view);
                } else if (i == 1) {
                    ul.g(url);
                    new h41(oc8Var.z0.C0, b83Var).k(false).j();
                }
            }
        };
        qy0Var.L = charSequenceArr;
        qy0Var.K = onClickListener;
        qy0Var.G0 = new o1(rcbVar, (byte) 29);
        qy0Var.G(svb.w0(svb.h5, b83Var));
        ((ujb) dd8Var.q1).h(qy0Var);
    }

    @Override // zeb
    public final void I(ueb uebVar) {
        if (uebVar == null) {
            return;
        }
        final TLRPC.Document document = uebVar.g;
        final byte b = 1;
        dd8 dd8Var = this.z0;
        dkb dkbVar = this.x0;
        final b83 b83Var = this.y0;
        if (document != null) {
            sy5 I = sy5.I(dkbVar.w, b83Var, dd8Var.k0);
            I.i = (byte) 3;
            I.d0(-ul.M(8.0f), 0.0f);
            final byte b2 = 0;
            I.l(R.drawable.msg_saved, fg6.M0(2131744321, null), new Runnable(this) { // from class: lc8
                public final /* synthetic */ oc8 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b3 = b2;
                    b83 b83Var2 = b83Var;
                    TLRPC.Document document2 = document;
                    oc8 oc8Var = this.b;
                    switch (b3) {
                        case 0:
                            dd8 dd8Var2 = oc8Var.z0;
                            vea B = vea.B(dd8Var2.c2);
                            TLRPC.TL_document tL_document = (TLRPC.TL_document) document2;
                            long e = uic.h(dd8Var2.c2).e();
                            cd8 cd8Var = dd8Var2.o1;
                            B.q0(tea.f(tL_document, null, null, e, null, null, null, null, null, null, false, 0, 0, 0, cd8Var != null ? cd8Var.a : null, null, false));
                            new h41(dd8Var2.C0, b83Var2).Q(R.raw.saved_messages, 36, ul.P2(fg6.M0(2131744320, null), -1, 2, new uc((byte) 15), null)).k(true);
                            break;
                        default:
                            dd8 dd8Var3 = oc8Var.z0;
                            TLRPC.TL_account_saveMusic tL_account_saveMusic = new TLRPC.TL_account_saveMusic();
                            TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
                            tL_account_saveMusic.id = tL_inputDocument;
                            tL_inputDocument.id = document2.id;
                            tL_inputDocument.access_hash = document2.access_hash;
                            tL_inputDocument.file_reference = document2.file_reference;
                            if (MediaController.z().R0 != null && MediaController.z().R0.b == uic.h(dd8Var3.c2).e()) {
                                lh7 lh7Var = MediaController.z().R0;
                                lh7Var.c.add(0, lh7Var.d(document2));
                                lh7Var.e();
                            }
                            ConnectionsManager.getInstance(dd8Var3.c2).sendRequest(tL_account_saveMusic, null);
                            new h41(dd8Var3.C0, b83Var2).Q(R.raw.ic_save_to_music, 36, fg6.M0(2131744322, null)).k(true);
                            break;
                    }
                }
            }, document instanceof TLRPC.TL_document);
            I.b(R.drawable.msg_tone_add, fg6.M0(2131744323, null), new Runnable(this) { // from class: lc8
                public final /* synthetic */ oc8 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b3 = b;
                    b83 b83Var2 = b83Var;
                    TLRPC.Document document2 = document;
                    oc8 oc8Var = this.b;
                    switch (b3) {
                        case 0:
                            dd8 dd8Var2 = oc8Var.z0;
                            vea B = vea.B(dd8Var2.c2);
                            TLRPC.TL_document tL_document = (TLRPC.TL_document) document2;
                            long e = uic.h(dd8Var2.c2).e();
                            cd8 cd8Var = dd8Var2.o1;
                            B.q0(tea.f(tL_document, null, null, e, null, null, null, null, null, null, false, 0, 0, 0, cd8Var != null ? cd8Var.a : null, null, false));
                            new h41(dd8Var2.C0, b83Var2).Q(R.raw.saved_messages, 36, ul.P2(fg6.M0(2131744320, null), -1, 2, new uc((byte) 15), null)).k(true);
                            break;
                        default:
                            dd8 dd8Var3 = oc8Var.z0;
                            TLRPC.TL_account_saveMusic tL_account_saveMusic = new TLRPC.TL_account_saveMusic();
                            TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
                            tL_account_saveMusic.id = tL_inputDocument;
                            tL_inputDocument.id = document2.id;
                            tL_inputDocument.access_hash = document2.access_hash;
                            tL_inputDocument.file_reference = document2.file_reference;
                            if (MediaController.z().R0 != null && MediaController.z().R0.b == uic.h(dd8Var3.c2).e()) {
                                lh7 lh7Var = MediaController.z().R0;
                                lh7Var.c.add(0, lh7Var.d(document2));
                                lh7Var.e();
                            }
                            ConnectionsManager.getInstance(dd8Var3.c2).sendRequest(tL_account_saveMusic, null);
                            new h41(dd8Var3.C0, b83Var2).Q(R.raw.ic_save_to_music, 36, fg6.M0(2131744322, null)).k(true);
                            break;
                    }
                }
            }, false);
            I.c0();
            return;
        }
        if (uebVar.e && uebVar.b != null && uebVar.d != null) {
            Bundle bundle = new Bundle();
            long longValue = uebVar.b.longValue();
            Long l = uebVar.b;
            if (longValue >= 0) {
                bundle.putLong("user_id", l.longValue());
            } else {
                bundle.putLong("chat_id", -l.longValue());
            }
            bundle.putInt("message_id", uebVar.d.intValue());
            dkbVar.L(new gw1(bundle));
            return;
        }
        if (uebVar.b == null || uebVar.c == null) {
            z31 Q = new h41(dd8Var.C0, b83Var).Q(R.raw.error, 36, fg6.M0(2131744260, null));
            Q.a = 3;
            Q.k(true);
        } else {
            qh7.s1(dd8Var.c2).O1().f0(uebVar.c.intValue(), uebVar.b.longValue(), new ov0((Object) this, (Object) uebVar, (Object) dkbVar, (Object) b83Var, (byte) 15));
        }
    }

    public final void M(int i, String str, CharacterStyle characterStyle, boolean z) {
        jub jubVar;
        if (z || ul.F3(str)) {
            b83 b83Var = this.y0;
            dkb dkbVar = this.x0;
            if (i == 0 || i == 2) {
                xj.o0(dkbVar.f, str, true, true, true, (!(characterStyle instanceof egc) || (jubVar = ((egc) characterStyle).a) == null || (jubVar.a & 1024) == 0) ? false : true, null, null, b83Var);
                return;
            } else {
                if (i == 1) {
                    xj.o0(dkbVar.f, str, true, true, false, false, null, null, b83Var);
                    return;
                }
                return;
            }
        }
        if (i == 0) {
            q11.s(getContext(), Uri.parse(str), true, true, null);
        } else if (i == 1) {
            q11.s(getContext(), Uri.parse(str), false, false, null);
        } else if (i == 2) {
            q11.s(getContext(), Uri.parse(str), false, true, null);
        }
    }
}
