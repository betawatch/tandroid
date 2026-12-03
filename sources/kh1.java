// default package

import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_payments;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class kh1 extends bec {
    public static final /* synthetic */ int b = 0;

    static {
        bec.h(new kh1());
    }

    @Override // bec
    public final void b(View view, cec cecVar, boolean z, lfc lfcVar, qfc qfcVar) {
        Object obj = cecVar.H;
        if (!(obj instanceof TL_payments.connectedBotStarRef)) {
            if (obj instanceof TL_payments.starRefProgram) {
                lh1 lh1Var = (lh1) view;
                TL_payments.starRefProgram starrefprogram = (TL_payments.starRefProgram) obj;
                boolean z2 = cecVar.s;
                TLRPC.User X1 = zg7.s1(lh1Var.a).X1(Long.valueOf(starrefprogram.bot_id));
                oc0 oc0Var = new oc0((stb) null);
                oc0Var.q(X1);
                lh1Var.c.g(X1, oc0Var);
                lh1Var.h.setText(mhc.r(X1));
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                if (starrefprogram.commission_permille > 0) {
                    spannableStringBuilder.append((CharSequence) " d");
                    fi4 fi4Var = new fi4();
                    int i = xtb.lk;
                    fi4Var.f = xtb.v0(i, null);
                    fi4Var.r = i;
                    fi4Var.s = null;
                    fi4Var.n = true;
                    fi4Var.w = cc.J0(starrefprogram.commission_permille);
                    if (fi4Var.c != null) {
                        fi4Var.c = null;
                        fi4Var.a();
                    }
                    spannableStringBuilder.setSpan(fi4Var, 1, 2, 33);
                }
                int i2 = starrefprogram.duration_months;
                if (i2 == 0) {
                    spannableStringBuilder.append((CharSequence) pf6.M0(2131748729, null));
                } else if (i2 < 12 || i2 % 12 != 0) {
                    spannableStringBuilder.append((CharSequence) pf6.G(i2, "Months", new Object[0]));
                } else {
                    spannableStringBuilder.append((CharSequence) pf6.G(i2 / 12, "Years", new Object[0]));
                }
                lh1Var.n.setText(spannableStringBuilder);
                lh1Var.r.setVisibility(z2 ? 0 : 8);
                lh1Var.d.setVisibility(8);
                lh1Var.f.setVisibility(8);
                lh1Var.e.setVisibility(8);
                lh1Var.s = z;
                lh1Var.setWillNotDraw(!z);
                return;
            }
            return;
        }
        lh1 lh1Var2 = (lh1) view;
        TL_payments.connectedBotStarRef connectedbotstarref = (TL_payments.connectedBotStarRef) obj;
        boolean z3 = cecVar.s;
        stb stbVar = lh1Var2.b;
        View view2 = lh1Var2.e;
        ImageView imageView = lh1Var2.f;
        TLRPC.User X12 = zg7.s1(lh1Var2.a).X1(Long.valueOf(connectedbotstarref.bot_id));
        oc0 oc0Var2 = new oc0((stb) null);
        oc0Var2.q(X12);
        lh1Var2.c.g(X12, oc0Var2);
        TextView textView = lh1Var2.h;
        textView.setText(sx3.m(mhc.r(X12), textView.getPaint().getFontMetricsInt(), false, null, 0));
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
        if (connectedbotstarref.commission_permille > 0) {
            spannableStringBuilder2.append((CharSequence) " d");
            fi4 fi4Var2 = new fi4();
            int i3 = xtb.lk;
            fi4Var2.f = xtb.v0(i3, null);
            fi4Var2.r = i3;
            fi4Var2.s = null;
            fi4Var2.n = true;
            fi4Var2.w = cc.J0(connectedbotstarref.commission_permille);
            if (fi4Var2.c != null) {
                fi4Var2.c = null;
                fi4Var2.a();
            }
            spannableStringBuilder2.setSpan(fi4Var2, 1, 2, 33);
        }
        int i4 = connectedbotstarref.duration_months;
        if (i4 == 0) {
            spannableStringBuilder2.append((CharSequence) pf6.M0(2131748729, null));
        } else if (i4 < 12 || i4 % 12 != 0) {
            spannableStringBuilder2.append((CharSequence) pf6.G(i4, "Months", new Object[0]));
        } else {
            spannableStringBuilder2.append((CharSequence) pf6.G(i4 / 12, "Years", new Object[0]));
        }
        lh1Var2.n.setText(spannableStringBuilder2);
        lh1Var2.r.setVisibility(z3 ? 0 : 8);
        lh1Var2.d.setVisibility(0);
        imageView.setVisibility(0);
        view2.setVisibility(0);
        ShapeDrawable K = xtb.K(ol.M(9.665f), xtb.v0(connectedbotstarref.revoked ? xtb.nk : xtb.lk, stbVar));
        rub M = vub.M(connectedbotstarref.revoked ? xtb.nk : xtb.lk);
        view2.setBackground(K);
        vub.j(view2, K, M, null, stbVar);
        imageView.setImageResource(connectedbotstarref.revoked ? R.drawable.msg_link_2 : R.drawable.msg_limit_links);
        imageView.setScaleX(connectedbotstarref.revoked ? 0.8f : 0.6f);
        imageView.setScaleY(connectedbotstarref.revoked ? 0.8f : 0.6f);
        lh1Var2.s = z;
        lh1Var2.setWillNotDraw(!z);
    }

    @Override // bec
    public final View d(Context context, mc9 mc9Var, int i, stb stbVar) {
        return new lh1(i, stbVar, context);
    }
}
