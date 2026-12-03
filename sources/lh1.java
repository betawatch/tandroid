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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class lh1 extends bec {
    public static final /* synthetic */ int b = 0;

    static {
        bec.h(new lh1());
    }

    @Override // bec
    public final void b(View view, cec cecVar, boolean z, lfc lfcVar, qfc qfcVar) {
        Object obj = cecVar.H;
        if (!(obj instanceof TL_payments.connectedBotStarRef)) {
            if (obj instanceof TL_payments.starRefProgram) {
                mh1 mh1Var = (mh1) view;
                TL_payments.starRefProgram starrefprogram = (TL_payments.starRefProgram) obj;
                boolean z2 = cecVar.s;
                TLRPC.User X1 = ah7.s1(mh1Var.a).X1(Long.valueOf(starrefprogram.bot_id));
                pc0 pc0Var = new pc0((stb) null);
                pc0Var.q(X1);
                mh1Var.c.g(X1, pc0Var);
                mh1Var.h.setText(mhc.r(X1));
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                if (starrefprogram.commission_permille > 0) {
                    spannableStringBuilder.append((CharSequence) " d");
                    fi4 fi4Var = new fi4();
                    int i = wtb.lk;
                    fi4Var.f = wtb.v0(i, null);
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
                    spannableStringBuilder.append((CharSequence) qf6.M0(2131748729, null));
                } else if (i2 < 12 || i2 % 12 != 0) {
                    spannableStringBuilder.append((CharSequence) qf6.G(i2, "Months", new Object[0]));
                } else {
                    spannableStringBuilder.append((CharSequence) qf6.G(i2 / 12, "Years", new Object[0]));
                }
                mh1Var.n.setText(spannableStringBuilder);
                mh1Var.r.setVisibility(z2 ? 0 : 8);
                mh1Var.d.setVisibility(8);
                mh1Var.f.setVisibility(8);
                mh1Var.e.setVisibility(8);
                mh1Var.s = z;
                mh1Var.setWillNotDraw(!z);
                return;
            }
            return;
        }
        mh1 mh1Var2 = (mh1) view;
        TL_payments.connectedBotStarRef connectedbotstarref = (TL_payments.connectedBotStarRef) obj;
        boolean z3 = cecVar.s;
        stb stbVar = mh1Var2.b;
        View view2 = mh1Var2.e;
        ImageView imageView = mh1Var2.f;
        TLRPC.User X12 = ah7.s1(mh1Var2.a).X1(Long.valueOf(connectedbotstarref.bot_id));
        pc0 pc0Var2 = new pc0((stb) null);
        pc0Var2.q(X12);
        mh1Var2.c.g(X12, pc0Var2);
        TextView textView = mh1Var2.h;
        textView.setText(tx3.m(mhc.r(X12), textView.getPaint().getFontMetricsInt(), false, null, 0));
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
        if (connectedbotstarref.commission_permille > 0) {
            spannableStringBuilder2.append((CharSequence) " d");
            fi4 fi4Var2 = new fi4();
            int i3 = wtb.lk;
            fi4Var2.f = wtb.v0(i3, null);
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
            spannableStringBuilder2.append((CharSequence) qf6.M0(2131748729, null));
        } else if (i4 < 12 || i4 % 12 != 0) {
            spannableStringBuilder2.append((CharSequence) qf6.G(i4, "Months", new Object[0]));
        } else {
            spannableStringBuilder2.append((CharSequence) qf6.G(i4 / 12, "Years", new Object[0]));
        }
        mh1Var2.n.setText(spannableStringBuilder2);
        mh1Var2.r.setVisibility(z3 ? 0 : 8);
        mh1Var2.d.setVisibility(0);
        imageView.setVisibility(0);
        view2.setVisibility(0);
        ShapeDrawable K = wtb.K(pl.M(9.665f), wtb.v0(connectedbotstarref.revoked ? wtb.nk : wtb.lk, stbVar));
        qub M = uub.M(connectedbotstarref.revoked ? wtb.nk : wtb.lk);
        view2.setBackground(K);
        uub.j(view2, K, M, null, stbVar);
        imageView.setImageResource(connectedbotstarref.revoked ? R.drawable.msg_link_2 : R.drawable.msg_limit_links);
        imageView.setScaleX(connectedbotstarref.revoked ? 0.8f : 0.6f);
        imageView.setScaleY(connectedbotstarref.revoked ? 0.8f : 0.6f);
        mh1Var2.s = z;
        mh1Var2.setWillNotDraw(!z);
    }

    @Override // bec
    public final View d(Context context, mc9 mc9Var, int i, stb stbVar) {
        return new mh1(i, stbVar, context);
    }
}
