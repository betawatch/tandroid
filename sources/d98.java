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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class d98 extends cbb {
    public final /* synthetic */ jgb x0;
    public final /* synthetic */ j63 y0;
    public final /* synthetic */ t98 z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d98(t98 t98Var, Context context, j63 j63Var, jgb jgbVar, j63 j63Var2) {
        super(context, j63Var);
        this.z0 = t98Var;
        this.x0 = jgbVar;
        this.y0 = j63Var2;
    }

    @Override // cbb
    public final void F(hm hmVar) {
        if (hmVar != null) {
            t98 t98Var = this.z0;
            if (t98Var.G1 != null) {
                TLRPC.Document document = hmVar.document;
                if (document == null) {
                    document = wl.e(t98Var.s2, hmVar.documentId);
                }
                if (document != null) {
                    z88 z88Var = t98Var.S0;
                    j63 j63Var = this.y0;
                    w21 h = new e31(z88Var, j63Var).h(document, 2, new jp7((Object) this, (Object) this.x0, (Object) j63Var, (byte) 2));
                    if (h != null) {
                        h.a = 1;
                        h.k(true);
                    }
                }
            }
        }
    }

    @Override // cbb
    public final void G(CharacterStyle characterStyle, View view) {
        jgb jgbVar = this.x0;
        e eVar = jgbVar.f;
        boolean z = characterStyle instanceof hcc;
        t98 t98Var = this.z0;
        if (z) {
            TLRPC.User X1 = ef7.s1(t98Var.s2).X1(Utilities.A(((hcc) characterStyle).getURL()));
            if (X1 != null) {
                ef7.s1(t98Var.s2).I3(X1, null, eVar, 0);
                return;
            }
            return;
        }
        if (!(characterStyle instanceof ecc)) {
            if (characterStyle instanceof URLSpan) {
                M(2, ((URLSpan) characterStyle).getURL(), characterStyle, characterStyle instanceof gcc);
                return;
            }
            if (characterStyle instanceof dcc) {
                ((dcc) characterStyle).a();
                new e31(t98Var.S0, this.y0).i(xd6.M0(2131743839, null)).j();
                return;
            } else {
                if (characterStyle instanceof ClickableSpan) {
                    ((ClickableSpan) characterStyle).onClick(view);
                    return;
                }
                return;
            }
        }
        String url = ((ecc) characterStyle).getURL();
        if (url != null && (url.startsWith("#") || url.startsWith("$"))) {
            if (url.contains("@")) {
                jgbVar.L(new wg5(url, null));
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 3);
            bundle.putString("hashtag", url);
            jgbVar.L(new lo6(bundle, null));
            return;
        }
        String c = n01.c(url);
        if (c == null) {
            M(0, url, characterStyle, false);
            return;
        }
        String lowerCase = c.toLowerCase();
        if (url.startsWith("@")) {
            ef7.s1(t98Var.s2).H3(lowerCase, eVar, 0, null);
        } else {
            M(0, url, characterStyle, false);
        }
    }

    @Override // cbb
    public final void H(final URLSpan uRLSpan, final View view, lqa lqaVar) {
        String str;
        final String url = uRLSpan.getURL();
        String url2 = uRLSpan.getURL();
        try {
            try {
                Uri parse = Uri.parse(url2);
                url2 = n01.x(parse, null, null, n01.a(parse.getHost()), null);
            } catch (Exception e) {
                ed4.g(e, false);
            }
            str = URLDecoder.decode(url2.replaceAll("\\+", "%2b"), "UTF-8");
        } catch (Exception e2) {
            ed4.g(e2, true);
            str = url2;
        }
        try {
            performHapticFeedback(0, 1);
        } catch (Exception unused) {
        }
        Context context = getContext();
        final j63 j63Var = this.y0;
        nx0 nx0Var = new nx0(1, (trb) j63Var, context, false);
        nx0Var.J();
        nx0Var.P = str;
        nx0Var.Q = false;
        nx0Var.R = true;
        t98 t98Var = this.z0;
        s98 s98Var = t98Var.E1;
        CharSequence[] charSequenceArr = (s98Var == null || s98Var.a()) ? new CharSequence[]{xd6.M0(2131747536, null), xd6.M0(2131751724, null)} : new CharSequence[]{xd6.M0(2131747536, null)};
        DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() { // from class: b98
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                d98 d98Var = d98.this;
                if (i == 0) {
                    d98Var.G(uRLSpan, view);
                } else if (i == 1) {
                    hl.g(url);
                    new e31(d98Var.z0.S0, j63Var).k(false).j();
                }
            }
        };
        nx0Var.M = charSequenceArr;
        nx0Var.L = onClickListener;
        nx0Var.I0 = new o1(lqaVar, (byte) 28);
        nx0Var.K(xrb.v0(xrb.h5, j63Var));
        ((agb) t98Var.G1).h(nx0Var);
    }

    @Override // cbb
    public final void I(xab xabVar) {
        if (xabVar == null) {
            return;
        }
        final TLRPC.Document document = xabVar.g;
        final byte b = 1;
        t98 t98Var = this.z0;
        jgb jgbVar = this.x0;
        final j63 j63Var = this.y0;
        if (document != null) {
            jw5 I = jw5.I(jgbVar.w, j63Var, t98Var.A0);
            I.i = (byte) 3;
            I.d0(-hl.M(8.0f), 0.0f);
            final byte b2 = 0;
            I.l(R.drawable.msg_saved, xd6.M0(2131744371, null), new Runnable(this) { // from class: a98
                public final /* synthetic */ d98 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b3 = b2;
                    j63 j63Var2 = j63Var;
                    TLRPC.Document document2 = document;
                    d98 d98Var = this.b;
                    switch (b3) {
                        case 0:
                            t98 t98Var2 = d98Var.z0;
                            kba B = kba.B(t98Var2.s2);
                            TLRPC.TL_document tL_document = (TLRPC.TL_document) document2;
                            long e = wec.h(t98Var2.s2).e();
                            s98 s98Var = t98Var2.E1;
                            B.q0(iba.f(tL_document, null, null, e, null, null, null, null, null, null, false, 0, 0, 0, s98Var != null ? s98Var.a : null, null, false));
                            new e31(t98Var2.S0, j63Var2).Q(R.raw.saved_messages, 36, hl.O2(xd6.M0(2131744370, null), -1, 2, new kc((byte) 15), null)).k(true);
                            break;
                        default:
                            t98 t98Var3 = d98Var.z0;
                            TLRPC.TL_account_saveMusic tL_account_saveMusic = new TLRPC.TL_account_saveMusic();
                            TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
                            tL_account_saveMusic.id = tL_inputDocument;
                            tL_inputDocument.id = document2.id;
                            tL_inputDocument.access_hash = document2.access_hash;
                            tL_inputDocument.file_reference = document2.file_reference;
                            if (MediaController.z().R0 != null && MediaController.z().R0.b == wec.h(t98Var3.s2).e()) {
                                ze7 ze7Var = MediaController.z().R0;
                                ze7Var.c.add(0, ze7Var.d(document2));
                                ze7Var.e();
                            }
                            ConnectionsManager.getInstance(t98Var3.s2).sendRequest(tL_account_saveMusic, null);
                            new e31(t98Var3.S0, j63Var2).Q(R.raw.ic_save_to_music, 36, xd6.M0(2131744372, null)).k(true);
                            break;
                    }
                }
            }, document instanceof TLRPC.TL_document);
            I.b(R.drawable.msg_tone_add, xd6.M0(2131744373, null), new Runnable(this) { // from class: a98
                public final /* synthetic */ d98 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b3 = b;
                    j63 j63Var2 = j63Var;
                    TLRPC.Document document2 = document;
                    d98 d98Var = this.b;
                    switch (b3) {
                        case 0:
                            t98 t98Var2 = d98Var.z0;
                            kba B = kba.B(t98Var2.s2);
                            TLRPC.TL_document tL_document = (TLRPC.TL_document) document2;
                            long e = wec.h(t98Var2.s2).e();
                            s98 s98Var = t98Var2.E1;
                            B.q0(iba.f(tL_document, null, null, e, null, null, null, null, null, null, false, 0, 0, 0, s98Var != null ? s98Var.a : null, null, false));
                            new e31(t98Var2.S0, j63Var2).Q(R.raw.saved_messages, 36, hl.O2(xd6.M0(2131744370, null), -1, 2, new kc((byte) 15), null)).k(true);
                            break;
                        default:
                            t98 t98Var3 = d98Var.z0;
                            TLRPC.TL_account_saveMusic tL_account_saveMusic = new TLRPC.TL_account_saveMusic();
                            TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
                            tL_account_saveMusic.id = tL_inputDocument;
                            tL_inputDocument.id = document2.id;
                            tL_inputDocument.access_hash = document2.access_hash;
                            tL_inputDocument.file_reference = document2.file_reference;
                            if (MediaController.z().R0 != null && MediaController.z().R0.b == wec.h(t98Var3.s2).e()) {
                                ze7 ze7Var = MediaController.z().R0;
                                ze7Var.c.add(0, ze7Var.d(document2));
                                ze7Var.e();
                            }
                            ConnectionsManager.getInstance(t98Var3.s2).sendRequest(tL_account_saveMusic, null);
                            new e31(t98Var3.S0, j63Var2).Q(R.raw.ic_save_to_music, 36, xd6.M0(2131744372, null)).k(true);
                            break;
                    }
                }
            }, false);
            I.c0();
            return;
        }
        if (xabVar.e && xabVar.b != null && xabVar.d != null) {
            Bundle bundle = new Bundle();
            long longValue = xabVar.b.longValue();
            Long l = xabVar.b;
            if (longValue >= 0) {
                bundle.putLong("user_id", l.longValue());
            } else {
                bundle.putLong("chat_id", -l.longValue());
            }
            bundle.putInt("message_id", xabVar.d.intValue());
            jgbVar.L(new cv1(bundle));
            return;
        }
        if (xabVar.b == null || xabVar.c == null) {
            w21 Q = new e31(t98Var.S0, j63Var).Q(R.raw.error, 36, xd6.M0(2131744310, null));
            Q.a = 3;
            Q.k(true);
        } else {
            ef7.s1(t98Var.s2).O1().f0(xabVar.c.intValue(), xabVar.b.longValue(), new ku0((Object) this, (Object) xabVar, (Object) jgbVar, (Object) j63Var, (byte) 14));
        }
    }

    public final void M(int i, String str, CharacterStyle characterStyle, boolean z) {
        pqb pqbVar;
        if (z || hl.E3(str)) {
            j63 j63Var = this.y0;
            jgb jgbVar = this.x0;
            if (i == 0 || i == 2) {
                jj.o0(jgbVar.f, str, true, true, true, (!(characterStyle instanceof gcc) || (pqbVar = ((gcc) characterStyle).a) == null || (pqbVar.a & 1024) == 0) ? false : true, null, null, j63Var);
                return;
            } else {
                if (i == 1) {
                    jj.o0(jgbVar.f, str, true, true, false, false, null, null, j63Var);
                    return;
                }
                return;
            }
        }
        if (i == 0) {
            n01.s(getContext(), Uri.parse(str), true, true, null);
        } else if (i == 1) {
            n01.s(getContext(), Uri.parse(str), false, false, null);
        } else if (i == 2) {
            n01.s(getContext(), Uri.parse(str), false, true, null);
        }
    }
}
