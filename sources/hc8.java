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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class hc8 extends qeb {
    public final /* synthetic */ ujb x0;
    public final /* synthetic */ w73 y0;
    public final /* synthetic */ wc8 z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hc8(wc8 wc8Var, Context context, w73 w73Var, ujb ujbVar, w73 w73Var2) {
        super(context, w73Var);
        this.z0 = wc8Var;
        this.x0 = ujbVar;
        this.y0 = w73Var2;
    }

    @Override // qeb
    public final void F(pm pmVar) {
        if (pmVar != null) {
            wc8 wc8Var = this.z0;
            if (wc8Var.K1 != null) {
                TLRPC.Document document = pmVar.document;
                if (document == null) {
                    document = em.e(wc8Var.w2, pmVar.documentId);
                }
                if (document != null) {
                    dc8 dc8Var = wc8Var.W0;
                    w73 w73Var = this.y0;
                    u31 h = new c41(dc8Var, w73Var).h(document, 2, new xr7((Object) this, (Object) this.x0, (Object) w73Var, (byte) 2));
                    if (h != null) {
                        h.a = 1;
                        h.k(true);
                    }
                }
            }
        }
    }

    @Override // qeb
    public final void G(CharacterStyle characterStyle, View view) {
        ujb ujbVar = this.x0;
        e eVar = ujbVar.f;
        boolean z = characterStyle instanceof yfc;
        wc8 wc8Var = this.z0;
        if (z) {
            TLRPC.User X1 = kh7.s1(wc8Var.w2).X1(Utilities.A(((yfc) characterStyle).getURL()));
            if (X1 != null) {
                kh7.s1(wc8Var.w2).J3(X1, null, eVar, 0);
                return;
            }
            return;
        }
        if (!(characterStyle instanceof vfc)) {
            if (characterStyle instanceof URLSpan) {
                M(2, ((URLSpan) characterStyle).getURL(), characterStyle, characterStyle instanceof xfc);
                return;
            }
            if (characterStyle instanceof ufc) {
                ((ufc) characterStyle).a();
                new c41(wc8Var.W0, this.y0).i(ag6.M0(2131743788, null)).j();
                return;
            } else {
                if (characterStyle instanceof ClickableSpan) {
                    ((ClickableSpan) characterStyle).onClick(view);
                    return;
                }
                return;
            }
        }
        String url = ((vfc) characterStyle).getURL();
        if (url != null && (url.startsWith("#") || url.startsWith("$"))) {
            if (url.contains("@")) {
                ujbVar.L(new xi5(url, null));
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 3);
            bundle.putString("hashtag", url);
            ujbVar.L(new pq6(bundle, null));
            return;
        }
        String c = l11.c(url);
        if (c == null) {
            M(0, url, characterStyle, false);
            return;
        }
        String lowerCase = c.toLowerCase();
        if (url.startsWith("@")) {
            kh7.s1(wc8Var.w2).I3(lowerCase, eVar, 0, null);
        } else {
            M(0, url, characterStyle, false);
        }
    }

    @Override // qeb
    public final void H(final URLSpan uRLSpan, final View view, icb icbVar) {
        String str;
        final String url = uRLSpan.getURL();
        String url2 = uRLSpan.getURL();
        try {
            try {
                Uri parse = Uri.parse(url2);
                url2 = l11.x(parse, null, null, l11.a(parse.getHost()), null);
            } catch (Exception e) {
                ef4.g(e, false);
            }
            str = URLDecoder.decode(url2.replaceAll("\\+", "%2b"), "UTF-8");
        } catch (Exception e2) {
            ef4.g(e2, true);
            str = url2;
        }
        try {
            performHapticFeedback(0, 1);
        } catch (Exception unused) {
        }
        Context context = getContext();
        final w73 w73Var = this.y0;
        ly0 ly0Var = new ly0(1, (hvb) w73Var, context, false);
        ly0Var.F();
        ly0Var.O = str;
        ly0Var.P = false;
        ly0Var.Q = true;
        wc8 wc8Var = this.z0;
        vc8 vc8Var = wc8Var.I1;
        CharSequence[] charSequenceArr = (vc8Var == null || vc8Var.a()) ? new CharSequence[]{ag6.M0(2131747491, null), ag6.M0(2131751724, null)} : new CharSequence[]{ag6.M0(2131747491, null)};
        DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() { // from class: fc8
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                hc8 hc8Var = hc8.this;
                if (i == 0) {
                    hc8Var.G(uRLSpan, view);
                } else if (i == 1) {
                    pl.g(url);
                    new c41(hc8Var.z0.W0, w73Var).k(false).j();
                }
            }
        };
        ly0Var.L = charSequenceArr;
        ly0Var.K = onClickListener;
        ly0Var.G0 = new o1(icbVar, (byte) 29);
        ly0Var.G(lvb.v0(lvb.h5, w73Var));
        ((ljb) wc8Var.K1).h(ly0Var);
    }

    @Override // qeb
    public final void I(leb lebVar) {
        if (lebVar == null) {
            return;
        }
        final TLRPC.Document document = lebVar.g;
        final byte b = 1;
        wc8 wc8Var = this.z0;
        ujb ujbVar = this.x0;
        final w73 w73Var = this.y0;
        if (document != null) {
            ny5 I = ny5.I(ujbVar.w, w73Var, wc8Var.E0);
            I.i = (byte) 3;
            I.d0(-pl.M(8.0f), 0.0f);
            final byte b2 = 0;
            I.l(R.drawable.msg_saved, ag6.M0(2131744320, null), new Runnable(this) { // from class: ec8
                public final /* synthetic */ hc8 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b3 = b2;
                    w73 w73Var2 = w73Var;
                    TLRPC.Document document2 = document;
                    hc8 hc8Var = this.b;
                    switch (b3) {
                        case 0:
                            wc8 wc8Var2 = hc8Var.z0;
                            kea B = kea.B(wc8Var2.w2);
                            TLRPC.TL_document tL_document = (TLRPC.TL_document) document2;
                            long e = nic.h(wc8Var2.w2).e();
                            vc8 vc8Var = wc8Var2.I1;
                            B.q0(iea.f(tL_document, null, null, e, null, null, null, null, null, null, false, 0, 0, 0, vc8Var != null ? vc8Var.a : null, null, false));
                            new c41(wc8Var2.W0, w73Var2).Q(R.raw.saved_messages, 36, pl.P2(ag6.M0(2131744319, null), -1, 2, new sc((byte) 15), null)).k(true);
                            break;
                        default:
                            wc8 wc8Var3 = hc8Var.z0;
                            TLRPC.TL_account_saveMusic tL_account_saveMusic = new TLRPC.TL_account_saveMusic();
                            TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
                            tL_account_saveMusic.id = tL_inputDocument;
                            tL_inputDocument.id = document2.id;
                            tL_inputDocument.access_hash = document2.access_hash;
                            tL_inputDocument.file_reference = document2.file_reference;
                            if (MediaController.z().R0 != null && MediaController.z().R0.b == nic.h(wc8Var3.w2).e()) {
                                fh7 fh7Var = MediaController.z().R0;
                                fh7Var.c.add(0, fh7Var.d(document2));
                                fh7Var.e();
                            }
                            ConnectionsManager.getInstance(wc8Var3.w2).sendRequest(tL_account_saveMusic, null);
                            new c41(wc8Var3.W0, w73Var2).Q(R.raw.ic_save_to_music, 36, ag6.M0(2131744321, null)).k(true);
                            break;
                    }
                }
            }, document instanceof TLRPC.TL_document);
            I.b(R.drawable.msg_tone_add, ag6.M0(2131744322, null), new Runnable(this) { // from class: ec8
                public final /* synthetic */ hc8 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b3 = b;
                    w73 w73Var2 = w73Var;
                    TLRPC.Document document2 = document;
                    hc8 hc8Var = this.b;
                    switch (b3) {
                        case 0:
                            wc8 wc8Var2 = hc8Var.z0;
                            kea B = kea.B(wc8Var2.w2);
                            TLRPC.TL_document tL_document = (TLRPC.TL_document) document2;
                            long e = nic.h(wc8Var2.w2).e();
                            vc8 vc8Var = wc8Var2.I1;
                            B.q0(iea.f(tL_document, null, null, e, null, null, null, null, null, null, false, 0, 0, 0, vc8Var != null ? vc8Var.a : null, null, false));
                            new c41(wc8Var2.W0, w73Var2).Q(R.raw.saved_messages, 36, pl.P2(ag6.M0(2131744319, null), -1, 2, new sc((byte) 15), null)).k(true);
                            break;
                        default:
                            wc8 wc8Var3 = hc8Var.z0;
                            TLRPC.TL_account_saveMusic tL_account_saveMusic = new TLRPC.TL_account_saveMusic();
                            TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
                            tL_account_saveMusic.id = tL_inputDocument;
                            tL_inputDocument.id = document2.id;
                            tL_inputDocument.access_hash = document2.access_hash;
                            tL_inputDocument.file_reference = document2.file_reference;
                            if (MediaController.z().R0 != null && MediaController.z().R0.b == nic.h(wc8Var3.w2).e()) {
                                fh7 fh7Var = MediaController.z().R0;
                                fh7Var.c.add(0, fh7Var.d(document2));
                                fh7Var.e();
                            }
                            ConnectionsManager.getInstance(wc8Var3.w2).sendRequest(tL_account_saveMusic, null);
                            new c41(wc8Var3.W0, w73Var2).Q(R.raw.ic_save_to_music, 36, ag6.M0(2131744321, null)).k(true);
                            break;
                    }
                }
            }, false);
            I.c0();
            return;
        }
        if (lebVar.e && lebVar.b != null && lebVar.d != null) {
            Bundle bundle = new Bundle();
            long longValue = lebVar.b.longValue();
            Long l = lebVar.b;
            if (longValue >= 0) {
                bundle.putLong("user_id", l.longValue());
            } else {
                bundle.putLong("chat_id", -l.longValue());
            }
            bundle.putInt("message_id", lebVar.d.intValue());
            ujbVar.L(new bw1(bundle));
            return;
        }
        if (lebVar.b == null || lebVar.c == null) {
            u31 Q = new c41(wc8Var.W0, w73Var).Q(R.raw.error, 36, ag6.M0(2131744259, null));
            Q.a = 3;
            Q.k(true);
        } else {
            kh7.s1(wc8Var.w2).O1().f0(lebVar.c.intValue(), lebVar.b.longValue(), new jv0((Object) this, (Object) lebVar, (Object) ujbVar, (Object) w73Var, (byte) 15));
        }
    }

    public final void M(int i, String str, CharacterStyle characterStyle, boolean z) {
        cub cubVar;
        if (z || pl.F3(str)) {
            w73 w73Var = this.y0;
            ujb ujbVar = this.x0;
            if (i == 0 || i == 2) {
                rj.o0(ujbVar.f, str, true, true, true, (!(characterStyle instanceof xfc) || (cubVar = ((xfc) characterStyle).a) == null || (cubVar.a & 1024) == 0) ? false : true, null, null, w73Var);
                return;
            } else {
                if (i == 1) {
                    rj.o0(ujbVar.f, str, true, true, false, false, null, null, w73Var);
                    return;
                }
                return;
            }
        }
        if (i == 0) {
            l11.s(getContext(), Uri.parse(str), true, true, null);
        } else if (i == 1) {
            l11.s(getContext(), Uri.parse(str), false, false, null);
        } else if (i == 2) {
            l11.s(getContext(), Uri.parse(str), false, true, null);
        }
    }
}
