// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class jh4 extends ka {
    public final Context d;
    public final /* synthetic */ mh4 e;

    public jh4(mh4 mh4Var, Context context) {
        this.e = mh4Var;
        this.d = context;
    }

    @Override // sb9
    public final boolean D(yc9 yc9Var) {
        int i = yc9Var.f;
        return (i == 3 || i == 0 || i == 2 || i == 5 || i == 9 || i == 11) ? false : true;
    }

    @Override // bc9
    public final int b() {
        return this.e.Q.size();
    }

    @Override // bc9
    public final int d(int i) {
        ch4 ch4Var = (ch4) this.e.Q.get(i);
        if (ch4Var == null) {
            return 3;
        }
        return ch4Var.a;
    }

    @Override // bc9
    public final void t(yc9 yc9Var, int i) {
        String M0;
        int i2;
        mh4 mh4Var = this.e;
        ArrayList arrayList = mh4Var.Q;
        ch4 ch4Var = (ch4) arrayList.get(i);
        if (ch4Var != null) {
            int i3 = i + 1;
            boolean z = false;
            boolean z2 = (i3 >= arrayList.size() || (i2 = ((ch4) arrayList.get(i3)).a) == 3 || i2 == 6) ? false : true;
            int i4 = yc9Var.f;
            View view = yc9Var.a;
            if (i4 == 0) {
                mi5 mi5Var = (mi5) view;
                boolean z3 = ch4Var.f;
                String str = ch4Var.d;
                if (z3) {
                    mi5Var.setText(mh4.D0(0, str, false));
                    return;
                } else {
                    mi5Var.setText(str);
                    return;
                }
            }
            if (i4 == 1) {
                yfc yfcVar = (yfc) view;
                String str2 = ch4Var.i;
                if (str2 != null) {
                    yfcVar.d(str2, ch4Var.d, null, z2);
                    return;
                }
                long j = ch4Var.h;
                if (j > 0) {
                    TLRPC.User X1 = mh4Var.getMessagesController().X1(Long.valueOf(j));
                    if (X1 != null) {
                        yfcVar.d(X1, null, X1.bot ? ve6.M0(2131753141, null) : X1.contact ? ve6.M0(2131750749, null) : ve6.M0(2131750676, null), z2);
                        return;
                    }
                    return;
                }
                TLRPC.Chat M02 = mh4Var.getMessagesController().M0(Long.valueOf(-j));
                if (M02 != null) {
                    if (ae2.Y(M02)) {
                        M0 = ve6.M0(2131751947, null);
                    } else if (M02.participants_count != 0) {
                        boolean V = ae2.V(M02);
                        int i5 = M02.participants_count;
                        M0 = V ? ve6.H(',', "Subscribers", i5) : ve6.H(',', "Members", i5);
                    } else {
                        M0 = !ae2.t0(M02) ? (!ae2.T(M02) || M02.megagroup) ? ve6.M0(2131748387, null) : ve6.M0(2131752291, null) : (!ae2.T(M02) || M02.megagroup) ? ve6.M0(2131748384, null) : ve6.M0(2131752280, null);
                    }
                    yfcVar.d(M02, null, M0, z2);
                    return;
                }
                return;
            }
            if (i4 != 4) {
                switch (i4) {
                    case 6:
                        ((lqb) view).setText(ch4Var.d);
                        break;
                    case 7:
                        ((gh4) view).e(ch4Var.m, z2);
                        break;
                    case 8:
                        tg4 tg4Var = (tg4) view;
                        if (tg4Var.c != z2) {
                            tg4Var.c = z2;
                            tg4Var.setWillNotDraw(!z2);
                            break;
                        }
                        break;
                    case 9:
                        ah4 ah4Var = (ah4) view;
                        mh4Var.J = ah4Var;
                        ah4Var.e(gm.cloneSpans(mh4Var.x, -1, ah4Var.s.getPaint().getFontMetricsInt(), 0.5f), false);
                        mh4Var.J.d(mh4Var.getUserConfig().p() ? mh4Var.F : -1, false);
                        mh4Var.J.setText(ve6.M0(2131750574, null));
                        break;
                    case 10:
                        m88 m88Var = (m88) view;
                        m88Var.setCloseAsLock(!mh4Var.getUserConfig().p());
                        m88Var.a(mh4Var.getUserConfig().p() ? mh4Var.F : -1, false);
                        m88Var.setOnColorClick(new gy1(this, m88Var, (byte) 21));
                        break;
                    case 11:
                        bh4 bh4Var = (bh4) view;
                        mh4Var.K = bh4Var;
                        bh4Var.setText(ch4Var.d);
                        ri riVar = bh4Var.r;
                        riVar.setText(ch4Var.e);
                        riVar.setOnClickListener(ch4Var.c);
                        break;
                }
                return;
            }
            rg4 rg4Var = (rg4) view;
            boolean z4 = ch4Var.l;
            ImageView imageView = rg4Var.a;
            TextView textView = rg4Var.b;
            aub.s(imageView, z4 ? ctb.q7 : ctb.o6, null, PorterDuff.Mode.MULTIPLY);
            aub.X(textView, z4 ? ctb.p7 : ctb.q6, null);
            int i6 = ch4Var.k;
            String str3 = ch4Var.d;
            ImageView imageView2 = rg4Var.a;
            int i7 = ve6.a0 ? -1 : 1;
            if (i6 == 0) {
                imageView2.setVisibility(8);
            } else {
                imageView2.setVisibility(0);
                imageView2.setImageResource(i6);
            }
            if (ve6.a0) {
                ((ViewGroup.MarginLayoutParams) textView.getLayoutParams()).rightMargin = gl.M(i6 == 0 ? 24.0f : 72.0f);
            } else {
                ((ViewGroup.MarginLayoutParams) textView.getLayoutParams()).leftMargin = gl.M(i6 == 0 ? 24.0f : 72.0f);
            }
            textView.setText(str3);
            if (!z2 && i6 != 0) {
                z = true;
            }
            Boolean bool = rg4Var.e;
            if (bool == null || bool.booleanValue() != z) {
                rg4Var.e = Boolean.valueOf(z);
                if (rg4Var.c == i6) {
                    textView.clearAnimation();
                    textView.animate().translationX(z ? gl.M(i7 * (-7)) : 0.0f).setDuration(180L).setInterpolator(q53.h).start();
                } else {
                    textView.setTranslationX(z ? gl.M(i7 * (-7)) : 0.0f);
                }
            }
            rg4Var.d = z2;
            rg4Var.setWillNotDraw(!z2);
            rg4Var.c = i6;
        }
    }

    @Override // bc9
    public final yc9 x(ViewGroup viewGroup, int i) {
        ysb ysbVar;
        int i2;
        View view;
        int i3;
        View view2;
        int i4;
        int i5;
        ysb ysbVar2;
        ysb ysbVar3;
        Context context = this.d;
        mh4 mh4Var = this.e;
        switch (i) {
            case 0:
                view2 = new mi5(context, 22);
                view = view2;
                break;
            case 1:
                yfc yfcVar = new yfc(context, 6, 0, false);
                yfcVar.setSelfAsSavedMessages(true);
                view = yfcVar;
                break;
            case 2:
                vra vraVar = (vra) mh4Var.fragmentView;
                String M0 = ve6.M0(2131750689, null);
                ysbVar = ((e) mh4Var).resourceProvider;
                hh4 hh4Var = new hh4(this.d, vraVar, M0, false, 12, ysbVar);
                mh4Var.L = hh4Var;
                hh4Var.r = false;
                hh4Var.s = true;
                uu3 uu3Var = hh4Var.b;
                uu3Var.getEditText().setEmojiColor(Integer.valueOf(mh4Var.getThemedColor(ctb.Fi)));
                uu3Var.setEmojiViewCacheType(25);
                uu3Var.setText(mh4Var.x);
                i2 = ((e) mh4Var).currentAccount;
                vl.r(i2, mh4Var.y);
                gv3 editText = uu3Var.getEditText();
                editText.addTextChangedListener(new fi());
                editText.addTextChangedListener(new b7(this, (byte) 23));
                editText.setPadding(gl.M(7.0f), editText.getPaddingTop(), editText.getPaddingRight(), editText.getPaddingBottom());
                uu3Var.getEditText().setImeOptions(268435462);
                view = hh4Var;
                break;
            case 3:
                view = new oha(context, (mm9) null);
                break;
            case 4:
                rg4 rg4Var = new rg4(context);
                rg4Var.d = true;
                rg4Var.e = null;
                ImageView imageView = new ImageView(context);
                rg4Var.a = imageView;
                imageView.setScaleType(ImageView.ScaleType.CENTER);
                rg4Var.addView(imageView, uxe.d(24, 24.0f, (ve6.a0 ? 5 : 3) | 16, 24.0f, 0.0f, 24.0f, 0.0f));
                TextView textView = new TextView(context);
                rg4Var.b = textView;
                textView.setTextSize(1, 16.0f);
                textView.setLines(1);
                textView.setSingleLine();
                int i6 = 24;
                if (ve6.a0) {
                    i3 = 24;
                    i6 = 0;
                } else {
                    i3 = 0;
                }
                textView.setPadding(i3, 0, i6, 0);
                textView.setGravity(ve6.a0 ? 5 : 3);
                boolean z = ve6.a0;
                rg4Var.addView(textView, uxe.d(-1, -2.0f, 23, z ? 0.0f : 72.0f, 0.0f, z ? 72.0f : 0.0f, 0.0f));
                view = rg4Var;
                break;
            case 5:
                yc ycVar = new yc(context, (byte) 22);
                u69 u69Var = new u69(context);
                ycVar.b = u69Var;
                u69Var.f(R.raw.filter_new, 100, 100, null);
                u69Var.setScaleType(ImageView.ScaleType.CENTER);
                u69Var.d();
                ycVar.addView(u69Var, uxe.d(100, 100.0f, 17, 0.0f, 0.0f, 0.0f, 0.0f));
                u69Var.setOnClickListener(new ri3(ycVar, (byte) 13));
                view2 = ycVar;
                view = view2;
                break;
            case 6:
            default:
                view = new lqb(context);
                break;
            case 7:
                i4 = ((e) mh4Var).currentAccount;
                view = new ih4(this, this.d, mh4Var, i4, mh4Var.r.a);
                break;
            case 8:
                view = new tg4(context);
                break;
            case 9:
                view = new ah4(mh4Var, context);
                break;
            case 10:
                Activity parentActivity = mh4Var.getParentActivity();
                i5 = ((e) mh4Var).currentAccount;
                ysbVar2 = ((e) mh4Var).resourceProvider;
                view = new m88(2, i5, ysbVar2, parentActivity);
                break;
            case 11:
                ysbVar3 = ((e) mh4Var).resourceProvider;
                view = new bh4(context, ysbVar3);
                break;
        }
        return new db9(view);
    }

    @Override // bc9
    public final void y(yc9 yc9Var) {
        int i = yc9Var.f;
        if (i == 2 || i != 9) {
            return;
        }
        ah4 ah4Var = (ah4) yc9Var.a;
        mh4 mh4Var = this.e;
        ah4Var.e(gm.cloneSpans(mh4Var.x, -1, mh4Var.J.s.getPaint().getFontMetricsInt(), 0.5f), true);
    }

    @Override // bc9
    public final void z(yc9 yc9Var) {
        if (yc9Var.f == 2) {
            xu3 xu3Var = (xu3) yc9Var.a;
            xu3Var.b.m(true);
            xu3Var.b.l();
        }
    }
}
