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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class jj4 extends oa {
    public final Context d;
    public final /* synthetic */ mj4 e;

    public jj4(mj4 mj4Var, Context context) {
        this.e = mj4Var;
        this.d = context;
    }

    @Override // cg9
    public final boolean D(eh9 eh9Var) {
        int i = eh9Var.f;
        return (i == 3 || i == 0 || i == 2 || i == 5 || i == 9 || i == 11) ? false : true;
    }

    @Override // ig9
    public final int b() {
        return this.e.Q.size();
    }

    @Override // ig9
    public final int d(int i) {
        dj4 dj4Var = (dj4) this.e.Q.get(i);
        if (dj4Var == null) {
            return 3;
        }
        return dj4Var.a;
    }

    @Override // ig9
    public final void t(eh9 eh9Var, int i) {
        String M0;
        int i2;
        mj4 mj4Var = this.e;
        ArrayList arrayList = mj4Var.Q;
        dj4 dj4Var = (dj4) arrayList.get(i);
        if (dj4Var != null) {
            int i3 = i + 1;
            boolean z = false;
            boolean z2 = (i3 >= arrayList.size() || (i2 = ((dj4) arrayList.get(i3)).a) == 3 || i2 == 6) ? false : true;
            int i4 = eh9Var.f;
            View view = eh9Var.a;
            if (i4 == 0) {
                vl5 vl5Var = (vl5) view;
                boolean z3 = dj4Var.f;
                String str = dj4Var.d;
                if (z3) {
                    vl5Var.setText(mj4.F0(0, str, false));
                    return;
                } else {
                    vl5Var.setText(str);
                    return;
                }
            }
            if (i4 == 1) {
                alc alcVar = (alc) view;
                String str2 = dj4Var.i;
                if (str2 != null) {
                    alcVar.d(str2, dj4Var.d, null, z2);
                    return;
                }
                long j = dj4Var.h;
                if (j > 0) {
                    TLRPC.User X1 = mj4Var.getMessagesController().X1(Long.valueOf(j));
                    if (X1 != null) {
                        alcVar.d(X1, null, X1.bot ? hi6.M0(2131753143, null) : X1.contact ? hi6.M0(2131750751, null) : hi6.M0(2131750678, null), z2);
                        return;
                    }
                    return;
                }
                TLRPC.Chat M02 = mj4Var.getMessagesController().M0(Long.valueOf(-j));
                if (M02 != null) {
                    if (bf2.Y(M02)) {
                        M0 = hi6.M0(2131751949, null);
                    } else if (M02.participants_count != 0) {
                        boolean V = bf2.V(M02);
                        int i5 = M02.participants_count;
                        M0 = V ? hi6.H(',', "Subscribers", i5) : hi6.H(',', "Members", i5);
                    } else {
                        M0 = !bf2.t0(M02) ? (!bf2.T(M02) || M02.megagroup) ? hi6.M0(2131748359, null) : hi6.M0(2131752293, null) : (!bf2.T(M02) || M02.megagroup) ? hi6.M0(2131748356, null) : hi6.M0(2131752282, null);
                    }
                    alcVar.d(M02, null, M0, z2);
                    return;
                }
                return;
            }
            if (i4 != 4) {
                switch (i4) {
                    case 6:
                        ((mvb) view).setText(dj4Var.d);
                        break;
                    case 7:
                        ((gj4) view).e(dj4Var.m, z2);
                        break;
                    case 8:
                        vi4 vi4Var = (vi4) view;
                        if (vi4Var.c != z2) {
                            vi4Var.c = z2;
                            vi4Var.setWillNotDraw(!z2);
                            break;
                        }
                        break;
                    case 9:
                        bj4 bj4Var = (bj4) view;
                        mj4Var.J = bj4Var;
                        bj4Var.e(bn.cloneSpans(mj4Var.x, -1, bj4Var.s.getPaint().getFontMetricsInt(), 0.5f), false);
                        mj4Var.J.d(mj4Var.getUserConfig().p() ? mj4Var.F : -1, false);
                        mj4Var.J.setText(hi6.M0(2131750576, null));
                        break;
                    case 10:
                        tc8 tc8Var = (tc8) view;
                        tc8Var.setCloseAsLock(!mj4Var.getUserConfig().p());
                        tc8Var.a(mj4Var.getUserConfig().p() ? mj4Var.F : -1, false);
                        tc8Var.setOnColorClick(new ux1(this, tc8Var, (byte) 22));
                        break;
                    case 11:
                        cj4 cj4Var = (cj4) view;
                        mj4Var.K = cj4Var;
                        cj4Var.setText(dj4Var.d);
                        mj mjVar = cj4Var.r;
                        mjVar.setText(dj4Var.e);
                        mjVar.setOnClickListener(dj4Var.c);
                        break;
                }
                return;
            }
            ti4 ti4Var = (ti4) view;
            boolean z4 = dj4Var.l;
            ImageView imageView = ti4Var.a;
            TextView textView = ti4Var.b;
            ezb.s(imageView, z4 ? cyb.k7 : cyb.i6, null, PorterDuff.Mode.MULTIPLY);
            ezb.X(textView, z4 ? cyb.j7 : cyb.k6, null);
            int i6 = dj4Var.k;
            String str3 = dj4Var.d;
            ImageView imageView2 = ti4Var.a;
            int i7 = hi6.a0 ? -1 : 1;
            if (i6 == 0) {
                imageView2.setVisibility(8);
            } else {
                imageView2.setVisibility(0);
                imageView2.setImageResource(i6);
            }
            if (hi6.a0) {
                ((ViewGroup.MarginLayoutParams) textView.getLayoutParams()).rightMargin = bm.M(i6 == 0 ? 24.0f : 72.0f);
            } else {
                ((ViewGroup.MarginLayoutParams) textView.getLayoutParams()).leftMargin = bm.M(i6 == 0 ? 24.0f : 72.0f);
            }
            textView.setText(str3);
            if (!z2 && i6 != 0) {
                z = true;
            }
            Boolean bool = ti4Var.e;
            if (bool == null || bool.booleanValue() != z) {
                ti4Var.e = Boolean.valueOf(z);
                if (ti4Var.c == i6) {
                    textView.clearAnimation();
                    textView.animate().translationX(z ? bm.M(i7 * (-7)) : 0.0f).setDuration(180L).setInterpolator(f73.h).start();
                } else {
                    textView.setTranslationX(z ? bm.M(i7 * (-7)) : 0.0f);
                }
            }
            ti4Var.d = z2;
            ti4Var.setWillNotDraw(!z2);
            ti4Var.c = i6;
        }
    }

    @Override // ig9
    public final eh9 x(ViewGroup viewGroup, int i) {
        yxb yxbVar;
        int i2;
        View view;
        int i3;
        View view2;
        int i4;
        int i5;
        yxb yxbVar2;
        yxb yxbVar3;
        Context context = this.d;
        mj4 mj4Var = this.e;
        switch (i) {
            case 0:
                view2 = new vl5(context, 22);
                view = view2;
                break;
            case 1:
                alc alcVar = new alc(context, 6, 0, false);
                alcVar.setSelfAsSavedMessages(true);
                view = alcVar;
                break;
            case 2:
                mwa mwaVar = (mwa) mj4Var.fragmentView;
                String M0 = hi6.M0(2131750691, null);
                yxbVar = ((e) mj4Var).resourceProvider;
                hj4 hj4Var = new hj4(this.d, mwaVar, M0, false, 12, yxbVar);
                mj4Var.L = hj4Var;
                hj4Var.r = false;
                hj4Var.s = true;
                lw3 lw3Var = hj4Var.b;
                lw3Var.getEditText().setEmojiColor(Integer.valueOf(mj4Var.getThemedColor(cyb.xi)));
                lw3Var.setEmojiViewCacheType(25);
                lw3Var.setText(mj4Var.x);
                i2 = ((e) mj4Var).currentAccount;
                qm.r(i2, mj4Var.y);
                xw3 editText = lw3Var.getEditText();
                editText.addTextChangedListener(new aj());
                editText.addTextChangedListener(new d7(this, (byte) 22));
                editText.setPadding(bm.M(7.0f), editText.getPaddingTop(), editText.getPaddingRight(), editText.getPaddingBottom());
                lw3Var.getEditText().setImeOptions(268435462);
                view = hj4Var;
                break;
            case 3:
                view = new zla(context, (ps9) null);
                break;
            case 4:
                ti4 ti4Var = new ti4(context);
                ti4Var.d = true;
                ti4Var.e = null;
                ImageView imageView = new ImageView(context);
                ti4Var.a = imageView;
                imageView.setScaleType(ImageView.ScaleType.CENTER);
                ti4Var.addView(imageView, h3f.d(24, 24.0f, (hi6.a0 ? 5 : 3) | 16, 24.0f, 0.0f, 24.0f, 0.0f));
                TextView textView = new TextView(context);
                ti4Var.b = textView;
                textView.setTextSize(1, 16.0f);
                textView.setLines(1);
                textView.setSingleLine();
                int i6 = 24;
                if (hi6.a0) {
                    i3 = 24;
                    i6 = 0;
                } else {
                    i3 = 0;
                }
                textView.setPadding(i3, 0, i6, 0);
                textView.setGravity(hi6.a0 ? 5 : 3);
                boolean z = hi6.a0;
                ti4Var.addView(textView, h3f.d(-1, -2.0f, 23, z ? 0.0f : 72.0f, 0.0f, z ? 72.0f : 0.0f, 0.0f));
                view = ti4Var;
                break;
            case 5:
                kd kdVar = new kd(context, (byte) 22);
                gb9 gb9Var = new gb9(context);
                kdVar.b = gb9Var;
                gb9Var.f(R.raw.filter_new, 100, 100, null);
                gb9Var.setScaleType(ImageView.ScaleType.CENTER);
                gb9Var.d();
                kdVar.addView(gb9Var, h3f.d(100, 100.0f, 17, 0.0f, 0.0f, 0.0f, 0.0f));
                gb9Var.setOnClickListener(new vh3(kdVar, (byte) 14));
                view2 = kdVar;
                view = view2;
                break;
            case 6:
            default:
                view = new mvb(context);
                break;
            case 7:
                i4 = ((e) mj4Var).currentAccount;
                view = new ij4(this, this.d, mj4Var, i4, mj4Var.r.a);
                break;
            case 8:
                view = new vi4(context);
                break;
            case 9:
                view = new bj4(mj4Var, context);
                break;
            case 10:
                Activity parentActivity = mj4Var.getParentActivity();
                i5 = ((e) mj4Var).currentAccount;
                yxbVar2 = ((e) mj4Var).resourceProvider;
                view = new tc8(2, i5, yxbVar2, parentActivity);
                break;
            case 11:
                yxbVar3 = ((e) mj4Var).resourceProvider;
                view = new cj4(context, yxbVar3);
                break;
        }
        return new nf9(view);
    }

    @Override // ig9
    public final void y(eh9 eh9Var) {
        int i = eh9Var.f;
        if (i == 2 || i != 9) {
            return;
        }
        bj4 bj4Var = (bj4) eh9Var.a;
        mj4 mj4Var = this.e;
        bj4Var.e(bn.cloneSpans(mj4Var.x, -1, mj4Var.J.s.getPaint().getFontMetricsInt(), 0.5f), true);
    }

    @Override // ig9
    public final void z(eh9 eh9Var) {
        if (eh9Var.f == 2) {
            ow3 ow3Var = (ow3) eh9Var.a;
            ow3Var.b.m(true);
            ow3Var.b.l();
        }
    }
}
