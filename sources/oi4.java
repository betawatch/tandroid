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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class oi4 extends la {
    public final Context d;
    public final /* synthetic */ ri4 e;

    public oi4(ri4 ri4Var, Context context) {
        this.e = ri4Var;
        this.d = context;
    }

    @Override // sd9
    public final boolean D(ue9 ue9Var) {
        int i = ue9Var.f;
        return (i == 3 || i == 0 || i == 2 || i == 5 || i == 9 || i == 11) ? false : true;
    }

    @Override // yd9
    public final int b() {
        return this.e.Q.size();
    }

    @Override // yd9
    public final int d(int i) {
        ii4 ii4Var = (ii4) this.e.Q.get(i);
        if (ii4Var == null) {
            return 3;
        }
        return ii4Var.a;
    }

    @Override // yd9
    public final void t(ue9 ue9Var, int i) {
        String M0;
        int i2;
        ri4 ri4Var = this.e;
        ArrayList arrayList = ri4Var.Q;
        ii4 ii4Var = (ii4) arrayList.get(i);
        if (ii4Var != null) {
            int i3 = i + 1;
            boolean z = false;
            boolean z2 = (i3 >= arrayList.size() || (i2 = ((ii4) arrayList.get(i3)).a) == 3 || i2 == 6) ? false : true;
            int i4 = ue9Var.f;
            View view = ue9Var.a;
            if (i4 == 0) {
                pj5 pj5Var = (pj5) view;
                boolean z3 = ii4Var.f;
                String str = ii4Var.d;
                if (z3) {
                    pj5Var.setText(ri4.E0(0, str, false));
                    return;
                } else {
                    pj5Var.setText(str);
                    return;
                }
            }
            if (i4 == 1) {
                kic kicVar = (kic) view;
                String str2 = ii4Var.i;
                if (str2 != null) {
                    kicVar.d(str2, ii4Var.d, null, z2);
                    return;
                }
                long j = ii4Var.h;
                if (j > 0) {
                    TLRPC.User X1 = ri4Var.getMessagesController().X1(Long.valueOf(j));
                    if (X1 != null) {
                        kicVar.d(X1, null, X1.bot ? ag6.M0(2131753141, null) : X1.contact ? ag6.M0(2131750749, null) : ag6.M0(2131750676, null), z2);
                        return;
                    }
                    return;
                }
                TLRPC.Chat M02 = ri4Var.getMessagesController().M0(Long.valueOf(-j));
                if (M02 != null) {
                    if (ne2.Y(M02)) {
                        M0 = ag6.M0(2131751947, null);
                    } else if (M02.participants_count != 0) {
                        boolean V = ne2.V(M02);
                        int i5 = M02.participants_count;
                        M0 = V ? ag6.H(',', "Subscribers", i5) : ag6.H(',', "Members", i5);
                    } else {
                        M0 = !ne2.t0(M02) ? (!ne2.T(M02) || M02.megagroup) ? ag6.M0(2131748384, null) : ag6.M0(2131752291, null) : (!ne2.T(M02) || M02.megagroup) ? ag6.M0(2131748381, null) : ag6.M0(2131752280, null);
                    }
                    kicVar.d(M02, null, M0, z2);
                    return;
                }
                return;
            }
            if (i4 != 4) {
                switch (i4) {
                    case 6:
                        ((tsb) view).setText(ii4Var.d);
                        break;
                    case 7:
                        ((li4) view).e(ii4Var.m, z2);
                        break;
                    case 8:
                        zh4 zh4Var = (zh4) view;
                        if (zh4Var.c != z2) {
                            zh4Var.c = z2;
                            zh4Var.setWillNotDraw(!z2);
                            break;
                        }
                        break;
                    case 9:
                        gi4 gi4Var = (gi4) view;
                        ri4Var.J = gi4Var;
                        gi4Var.e(pm.cloneSpans(ri4Var.x, -1, gi4Var.s.getPaint().getFontMetricsInt(), 0.5f), false);
                        ri4Var.J.d(ri4Var.getUserConfig().p() ? ri4Var.F : -1, false);
                        ri4Var.J.setText(ag6.M0(2131750574, null));
                        break;
                    case 10:
                        la8 la8Var = (la8) view;
                        la8Var.setCloseAsLock(!ri4Var.getUserConfig().p());
                        la8Var.a(ri4Var.getUserConfig().p() ? ri4Var.F : -1, false);
                        la8Var.setOnColorClick(new ty1(this, la8Var, (byte) 21));
                        break;
                    case 11:
                        hi4 hi4Var = (hi4) view;
                        ri4Var.K = hi4Var;
                        hi4Var.setText(ii4Var.d);
                        aj ajVar = hi4Var.r;
                        ajVar.setText(ii4Var.e);
                        ajVar.setOnClickListener(ii4Var.c);
                        break;
                }
                return;
            }
            xh4 xh4Var = (xh4) view;
            boolean z4 = ii4Var.l;
            ImageView imageView = xh4Var.a;
            TextView textView = xh4Var.b;
            jwb.s(imageView, z4 ? lvb.q7 : lvb.o6, null, PorterDuff.Mode.MULTIPLY);
            jwb.X(textView, z4 ? lvb.p7 : lvb.q6, null);
            int i6 = ii4Var.k;
            String str3 = ii4Var.d;
            ImageView imageView2 = xh4Var.a;
            int i7 = ag6.a0 ? -1 : 1;
            if (i6 == 0) {
                imageView2.setVisibility(8);
            } else {
                imageView2.setVisibility(0);
                imageView2.setImageResource(i6);
            }
            if (ag6.a0) {
                ((ViewGroup.MarginLayoutParams) textView.getLayoutParams()).rightMargin = pl.M(i6 == 0 ? 24.0f : 72.0f);
            } else {
                ((ViewGroup.MarginLayoutParams) textView.getLayoutParams()).leftMargin = pl.M(i6 == 0 ? 24.0f : 72.0f);
            }
            textView.setText(str3);
            if (!z2 && i6 != 0) {
                z = true;
            }
            Boolean bool = xh4Var.e;
            if (bool == null || bool.booleanValue() != z) {
                xh4Var.e = Boolean.valueOf(z);
                if (xh4Var.c == i6) {
                    textView.clearAnimation();
                    textView.animate().translationX(z ? pl.M(i7 * (-7)) : 0.0f).setDuration(180L).setInterpolator(j63.h).start();
                } else {
                    textView.setTranslationX(z ? pl.M(i7 * (-7)) : 0.0f);
                }
            }
            xh4Var.d = z2;
            xh4Var.setWillNotDraw(!z2);
            xh4Var.c = i6;
        }
    }

    @Override // yd9
    public final ue9 x(ViewGroup viewGroup, int i) {
        hvb hvbVar;
        int i2;
        View view;
        int i3;
        View view2;
        int i4;
        int i5;
        hvb hvbVar2;
        hvb hvbVar3;
        Context context = this.d;
        ri4 ri4Var = this.e;
        switch (i) {
            case 0:
                view2 = new pj5(context, 22);
                view = view2;
                break;
            case 1:
                kic kicVar = new kic(context, 6, 0, false);
                kicVar.setSelfAsSavedMessages(true);
                view = kicVar;
                break;
            case 2:
                bua buaVar = (bua) ri4Var.fragmentView;
                String M0 = ag6.M0(2131750689, null);
                hvbVar = ((e) ri4Var).resourceProvider;
                mi4 mi4Var = new mi4(this.d, buaVar, M0, false, 12, hvbVar);
                ri4Var.L = mi4Var;
                mi4Var.r = false;
                mi4Var.s = true;
                pv3 pv3Var = mi4Var.b;
                pv3Var.getEditText().setEmojiColor(Integer.valueOf(ri4Var.getThemedColor(lvb.Fi)));
                pv3Var.setEmojiViewCacheType(25);
                pv3Var.setText(ri4Var.x);
                i2 = ((e) ri4Var).currentAccount;
                em.r(i2, ri4Var.y);
                bw3 editText = pv3Var.getEditText();
                editText.addTextChangedListener(new oi());
                editText.addTextChangedListener(new c7(this, (byte) 23));
                editText.setPadding(pl.M(7.0f), editText.getPaddingTop(), editText.getPaddingRight(), editText.getPaddingBottom());
                pv3Var.getEditText().setImeOptions(268435462);
                view = mi4Var;
                break;
            case 3:
                view = new mja(context, (io9) null);
                break;
            case 4:
                xh4 xh4Var = new xh4(context);
                xh4Var.d = true;
                xh4Var.e = null;
                ImageView imageView = new ImageView(context);
                xh4Var.a = imageView;
                imageView.setScaleType(ImageView.ScaleType.CENTER);
                xh4Var.addView(imageView, j0f.d(24, 24.0f, (ag6.a0 ? 5 : 3) | 16, 24.0f, 0.0f, 24.0f, 0.0f));
                TextView textView = new TextView(context);
                xh4Var.b = textView;
                textView.setTextSize(1, 16.0f);
                textView.setLines(1);
                textView.setSingleLine();
                int i6 = 24;
                if (ag6.a0) {
                    i3 = 24;
                    i6 = 0;
                } else {
                    i3 = 0;
                }
                textView.setPadding(i3, 0, i6, 0);
                textView.setGravity(ag6.a0 ? 5 : 3);
                boolean z = ag6.a0;
                xh4Var.addView(textView, j0f.d(-1, -2.0f, 23, z ? 0.0f : 72.0f, 0.0f, z ? 72.0f : 0.0f, 0.0f));
                view = xh4Var;
                break;
            case 5:
                hd hdVar = new hd(context, (byte) 22);
                x89 x89Var = new x89(context);
                hdVar.b = x89Var;
                x89Var.f(R.raw.filter_new, 100, 100, null);
                x89Var.setScaleType(ImageView.ScaleType.CENTER);
                x89Var.d();
                hdVar.addView(x89Var, j0f.d(100, 100.0f, 17, 0.0f, 0.0f, 0.0f, 0.0f));
                x89Var.setOnClickListener(new kj3(hdVar, (byte) 13));
                view2 = hdVar;
                view = view2;
                break;
            case 6:
            default:
                view = new tsb(context);
                break;
            case 7:
                i4 = ((e) ri4Var).currentAccount;
                view = new ni4(this, this.d, ri4Var, i4, ri4Var.r.a);
                break;
            case 8:
                view = new zh4(context);
                break;
            case 9:
                view = new gi4(ri4Var, context);
                break;
            case 10:
                Activity parentActivity = ri4Var.getParentActivity();
                i5 = ((e) ri4Var).currentAccount;
                hvbVar2 = ((e) ri4Var).resourceProvider;
                view = new la8(2, i5, hvbVar2, parentActivity);
                break;
            case 11:
                hvbVar3 = ((e) ri4Var).resourceProvider;
                view = new hi4(context, hvbVar3);
                break;
        }
        return new dd9(view);
    }

    @Override // yd9
    public final void y(ue9 ue9Var) {
        int i = ue9Var.f;
        if (i == 2 || i != 9) {
            return;
        }
        gi4 gi4Var = (gi4) ue9Var.a;
        ri4 ri4Var = this.e;
        gi4Var.e(pm.cloneSpans(ri4Var.x, -1, ri4Var.J.s.getPaint().getFontMetricsInt(), 0.5f), true);
    }

    @Override // yd9
    public final void z(ue9 ue9Var) {
        if (ue9Var.f == 2) {
            sv3 sv3Var = (sv3) ue9Var.a;
            sv3Var.b.m(true);
            sv3Var.b.l();
        }
    }
}
