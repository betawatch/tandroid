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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class hj4 extends oa {
    public final Context d;
    public final /* synthetic */ kj4 e;

    public hj4(kj4 kj4Var, Context context) {
        this.e = kj4Var;
        this.d = context;
    }

    @Override // zf9
    public final boolean D(bh9 bh9Var) {
        int i = bh9Var.f;
        return (i == 3 || i == 0 || i == 2 || i == 5 || i == 9 || i == 11) ? false : true;
    }

    @Override // fg9
    public final int b() {
        return this.e.Q.size();
    }

    @Override // fg9
    public final int d(int i) {
        bj4 bj4Var = (bj4) this.e.Q.get(i);
        if (bj4Var == null) {
            return 3;
        }
        return bj4Var.a;
    }

    @Override // fg9
    public final void t(bh9 bh9Var, int i) {
        String M0;
        int i2;
        kj4 kj4Var = this.e;
        ArrayList arrayList = kj4Var.Q;
        bj4 bj4Var = (bj4) arrayList.get(i);
        if (bj4Var != null) {
            int i3 = i + 1;
            boolean z = false;
            boolean z2 = (i3 >= arrayList.size() || (i2 = ((bj4) arrayList.get(i3)).a) == 3 || i2 == 6) ? false : true;
            int i4 = bh9Var.f;
            View view = bh9Var.a;
            if (i4 == 0) {
                tl5 tl5Var = (tl5) view;
                boolean z3 = bj4Var.f;
                String str = bj4Var.d;
                if (z3) {
                    tl5Var.setText(kj4.F0(0, str, false));
                    return;
                } else {
                    tl5Var.setText(str);
                    return;
                }
            }
            if (i4 == 1) {
                tkc tkcVar = (tkc) view;
                String str2 = bj4Var.i;
                if (str2 != null) {
                    tkcVar.d(str2, bj4Var.d, null, z2);
                    return;
                }
                long j = bj4Var.h;
                if (j > 0) {
                    TLRPC.User X1 = kj4Var.getMessagesController().X1(Long.valueOf(j));
                    if (X1 != null) {
                        tkcVar.d(X1, null, X1.bot ? fi6.M0(2131753143, null) : X1.contact ? fi6.M0(2131750751, null) : fi6.M0(2131750678, null), z2);
                        return;
                    }
                    return;
                }
                TLRPC.Chat M02 = kj4Var.getMessagesController().M0(Long.valueOf(-j));
                if (M02 != null) {
                    if (bf2.Y(M02)) {
                        M0 = fi6.M0(2131751949, null);
                    } else if (M02.participants_count != 0) {
                        boolean V = bf2.V(M02);
                        int i5 = M02.participants_count;
                        M0 = V ? fi6.H(',', "Subscribers", i5) : fi6.H(',', "Members", i5);
                    } else {
                        M0 = !bf2.t0(M02) ? (!bf2.T(M02) || M02.megagroup) ? fi6.M0(2131748359, null) : fi6.M0(2131752293, null) : (!bf2.T(M02) || M02.megagroup) ? fi6.M0(2131748356, null) : fi6.M0(2131752282, null);
                    }
                    tkcVar.d(M02, null, M0, z2);
                    return;
                }
                return;
            }
            if (i4 != 4) {
                switch (i4) {
                    case 6:
                        ((fvb) view).setText(bj4Var.d);
                        break;
                    case 7:
                        ((ej4) view).e(bj4Var.m, z2);
                        break;
                    case 8:
                        ti4 ti4Var = (ti4) view;
                        if (ti4Var.c != z2) {
                            ti4Var.c = z2;
                            ti4Var.setWillNotDraw(!z2);
                            break;
                        }
                        break;
                    case 9:
                        zi4 zi4Var = (zi4) view;
                        kj4Var.J = zi4Var;
                        zi4Var.e(bn.cloneSpans(kj4Var.x, -1, zi4Var.s.getPaint().getFontMetricsInt(), 0.5f), false);
                        kj4Var.J.d(kj4Var.getUserConfig().p() ? kj4Var.F : -1, false);
                        kj4Var.J.setText(fi6.M0(2131750576, null));
                        break;
                    case 10:
                        qc8 qc8Var = (qc8) view;
                        qc8Var.setCloseAsLock(!kj4Var.getUserConfig().p());
                        qc8Var.a(kj4Var.getUserConfig().p() ? kj4Var.F : -1, false);
                        qc8Var.setOnColorClick(new tx1(this, qc8Var, (byte) 22));
                        break;
                    case 11:
                        aj4 aj4Var = (aj4) view;
                        kj4Var.K = aj4Var;
                        aj4Var.setText(bj4Var.d);
                        mj mjVar = aj4Var.r;
                        mjVar.setText(bj4Var.e);
                        mjVar.setOnClickListener(bj4Var.c);
                        break;
                }
                return;
            }
            ri4 ri4Var = (ri4) view;
            boolean z4 = bj4Var.l;
            ImageView imageView = ri4Var.a;
            TextView textView = ri4Var.b;
            xyb.s(imageView, z4 ? vxb.k7 : vxb.i6, null, PorterDuff.Mode.MULTIPLY);
            xyb.X(textView, z4 ? vxb.j7 : vxb.k6, null);
            int i6 = bj4Var.k;
            String str3 = bj4Var.d;
            ImageView imageView2 = ri4Var.a;
            int i7 = fi6.a0 ? -1 : 1;
            if (i6 == 0) {
                imageView2.setVisibility(8);
            } else {
                imageView2.setVisibility(0);
                imageView2.setImageResource(i6);
            }
            if (fi6.a0) {
                ((ViewGroup.MarginLayoutParams) textView.getLayoutParams()).rightMargin = bm.M(i6 == 0 ? 24.0f : 72.0f);
            } else {
                ((ViewGroup.MarginLayoutParams) textView.getLayoutParams()).leftMargin = bm.M(i6 == 0 ? 24.0f : 72.0f);
            }
            textView.setText(str3);
            if (!z2 && i6 != 0) {
                z = true;
            }
            Boolean bool = ri4Var.e;
            if (bool == null || bool.booleanValue() != z) {
                ri4Var.e = Boolean.valueOf(z);
                if (ri4Var.c == i6) {
                    textView.clearAnimation();
                    textView.animate().translationX(z ? bm.M(i7 * (-7)) : 0.0f).setDuration(180L).setInterpolator(f73.h).start();
                } else {
                    textView.setTranslationX(z ? bm.M(i7 * (-7)) : 0.0f);
                }
            }
            ri4Var.d = z2;
            ri4Var.setWillNotDraw(!z2);
            ri4Var.c = i6;
        }
    }

    @Override // fg9
    public final bh9 x(ViewGroup viewGroup, int i) {
        rxb rxbVar;
        int i2;
        View view;
        int i3;
        View view2;
        int i4;
        int i5;
        rxb rxbVar2;
        rxb rxbVar3;
        Context context = this.d;
        kj4 kj4Var = this.e;
        switch (i) {
            case 0:
                view2 = new tl5(context, 22);
                view = view2;
                break;
            case 1:
                tkc tkcVar = new tkc(context, 6, 0, false);
                tkcVar.setSelfAsSavedMessages(true);
                view = tkcVar;
                break;
            case 2:
                jwa jwaVar = (jwa) kj4Var.fragmentView;
                String M0 = fi6.M0(2131750691, null);
                rxbVar = ((e) kj4Var).resourceProvider;
                fj4 fj4Var = new fj4(this.d, jwaVar, M0, false, 12, rxbVar);
                kj4Var.L = fj4Var;
                fj4Var.r = false;
                fj4Var.s = true;
                jw3 jw3Var = fj4Var.b;
                jw3Var.getEditText().setEmojiColor(Integer.valueOf(kj4Var.getThemedColor(vxb.xi)));
                jw3Var.setEmojiViewCacheType(25);
                jw3Var.setText(kj4Var.x);
                i2 = ((e) kj4Var).currentAccount;
                qm.r(i2, kj4Var.y);
                vw3 editText = jw3Var.getEditText();
                editText.addTextChangedListener(new aj());
                editText.addTextChangedListener(new d7(this, (byte) 22));
                editText.setPadding(bm.M(7.0f), editText.getPaddingTop(), editText.getPaddingRight(), editText.getPaddingBottom());
                jw3Var.getEditText().setImeOptions(268435462);
                view = fj4Var;
                break;
            case 3:
                view = new wla(context, (ms9) null);
                break;
            case 4:
                ri4 ri4Var = new ri4(context);
                ri4Var.d = true;
                ri4Var.e = null;
                ImageView imageView = new ImageView(context);
                ri4Var.a = imageView;
                imageView.setScaleType(ImageView.ScaleType.CENTER);
                ri4Var.addView(imageView, x2f.d(24, 24.0f, (fi6.a0 ? 5 : 3) | 16, 24.0f, 0.0f, 24.0f, 0.0f));
                TextView textView = new TextView(context);
                ri4Var.b = textView;
                textView.setTextSize(1, 16.0f);
                textView.setLines(1);
                textView.setSingleLine();
                int i6 = 24;
                if (fi6.a0) {
                    i3 = 24;
                    i6 = 0;
                } else {
                    i3 = 0;
                }
                textView.setPadding(i3, 0, i6, 0);
                textView.setGravity(fi6.a0 ? 5 : 3);
                boolean z = fi6.a0;
                ri4Var.addView(textView, x2f.d(-1, -2.0f, 23, z ? 0.0f : 72.0f, 0.0f, z ? 72.0f : 0.0f, 0.0f));
                view = ri4Var;
                break;
            case 5:
                kd kdVar = new kd(context, (byte) 22);
                db9 db9Var = new db9(context);
                kdVar.b = db9Var;
                db9Var.f(R.raw.filter_new, 100, 100, null);
                db9Var.setScaleType(ImageView.ScaleType.CENTER);
                db9Var.d();
                kdVar.addView(db9Var, x2f.d(100, 100.0f, 17, 0.0f, 0.0f, 0.0f, 0.0f));
                db9Var.setOnClickListener(new vh3(kdVar, (byte) 14));
                view2 = kdVar;
                view = view2;
                break;
            case 6:
            default:
                view = new fvb(context);
                break;
            case 7:
                i4 = ((e) kj4Var).currentAccount;
                view = new gj4(this, this.d, kj4Var, i4, kj4Var.r.a);
                break;
            case 8:
                view = new ti4(context);
                break;
            case 9:
                view = new zi4(kj4Var, context);
                break;
            case 10:
                Activity parentActivity = kj4Var.getParentActivity();
                i5 = ((e) kj4Var).currentAccount;
                rxbVar2 = ((e) kj4Var).resourceProvider;
                view = new qc8(2, i5, rxbVar2, parentActivity);
                break;
            case 11:
                rxbVar3 = ((e) kj4Var).resourceProvider;
                view = new aj4(context, rxbVar3);
                break;
        }
        return new kf9(view);
    }

    @Override // fg9
    public final void y(bh9 bh9Var) {
        int i = bh9Var.f;
        if (i == 2 || i != 9) {
            return;
        }
        zi4 zi4Var = (zi4) bh9Var.a;
        kj4 kj4Var = this.e;
        zi4Var.e(bn.cloneSpans(kj4Var.x, -1, kj4Var.J.s.getPaint().getFontMetricsInt(), 0.5f), true);
    }

    @Override // fg9
    public final void z(bh9 bh9Var) {
        if (bh9Var.f == 2) {
            mw3 mw3Var = (mw3) bh9Var.a;
            mw3Var.b.m(true);
            mw3Var.b.l();
        }
    }
}
