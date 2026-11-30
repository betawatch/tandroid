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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class ng4 extends la {
    public final Context d;
    public final /* synthetic */ qg4 e;

    public ng4(qg4 qg4Var, Context context) {
        this.e = qg4Var;
        this.d = context;
    }

    @Override // qa9
    public final boolean D(ub9 ub9Var) {
        int i = ub9Var.f;
        return (i == 3 || i == 0 || i == 2 || i == 5 || i == 9 || i == 11) ? false : true;
    }

    @Override // xa9
    public final int b() {
        return this.e.Q.size();
    }

    @Override // xa9
    public final int d(int i) {
        hg4 hg4Var = (hg4) this.e.Q.get(i);
        if (hg4Var == null) {
            return 3;
        }
        return hg4Var.a;
    }

    @Override // xa9
    public final void t(ub9 ub9Var, int i) {
        String M0;
        int i2;
        qg4 qg4Var = this.e;
        ArrayList arrayList = qg4Var.Q;
        hg4 hg4Var = (hg4) arrayList.get(i);
        if (hg4Var != null) {
            int i3 = i + 1;
            boolean z = false;
            boolean z2 = (i3 >= arrayList.size() || (i2 = ((hg4) arrayList.get(i3)).a) == 3 || i2 == 6) ? false : true;
            int i4 = ub9Var.f;
            View view = ub9Var.a;
            if (i4 == 0) {
                oh5 oh5Var = (oh5) view;
                boolean z3 = hg4Var.f;
                String str = hg4Var.d;
                if (z3) {
                    oh5Var.setText(qg4.D0(0, str, false));
                    return;
                } else {
                    oh5Var.setText(str);
                    return;
                }
            }
            if (i4 == 1) {
                tec tecVar = (tec) view;
                String str2 = hg4Var.i;
                if (str2 != null) {
                    tecVar.d(str2, hg4Var.d, null, z2);
                    return;
                }
                long j = hg4Var.h;
                if (j > 0) {
                    TLRPC.User X1 = qg4Var.getMessagesController().X1(Long.valueOf(j));
                    if (X1 != null) {
                        tecVar.d(X1, null, X1.bot ? xd6.M0(2131753141, null) : X1.contact ? xd6.M0(2131750749, null) : xd6.M0(2131750676, null), z2);
                        return;
                    }
                    return;
                }
                TLRPC.Chat M02 = qg4Var.getMessagesController().M0(Long.valueOf(-j));
                if (M02 != null) {
                    if (gd2.Y(M02)) {
                        M0 = xd6.M0(2131751947, null);
                    } else if (M02.participants_count != 0) {
                        boolean V = gd2.V(M02);
                        int i5 = M02.participants_count;
                        M0 = V ? xd6.H(',', "Subscribers", i5) : xd6.H(',', "Members", i5);
                    } else {
                        M0 = !gd2.t0(M02) ? (!gd2.T(M02) || M02.megagroup) ? xd6.M0(2131748387, null) : xd6.M0(2131752291, null) : (!gd2.T(M02) || M02.megagroup) ? xd6.M0(2131748384, null) : xd6.M0(2131752280, null);
                    }
                    tecVar.d(M02, null, M0, z2);
                    return;
                }
                return;
            }
            if (i4 != 4) {
                switch (i4) {
                    case 6:
                        ((fpb) view).setText(hg4Var.d);
                        break;
                    case 7:
                        ((kg4) view).e(hg4Var.m, z2);
                        break;
                    case 8:
                        zf4 zf4Var = (zf4) view;
                        if (zf4Var.c != z2) {
                            zf4Var.c = z2;
                            zf4Var.setWillNotDraw(!z2);
                            break;
                        }
                        break;
                    case 9:
                        fg4 fg4Var = (fg4) view;
                        qg4Var.J = fg4Var;
                        fg4Var.e(hm.cloneSpans(qg4Var.x, -1, fg4Var.s.getPaint().getFontMetricsInt(), 0.5f), false);
                        qg4Var.J.d(qg4Var.getUserConfig().p() ? qg4Var.F : -1, false);
                        qg4Var.J.setText(xd6.M0(2131750574, null));
                        break;
                    case 10:
                        j78 j78Var = (j78) view;
                        j78Var.setCloseAsLock(!qg4Var.getUserConfig().p());
                        j78Var.a(qg4Var.getUserConfig().p() ? qg4Var.F : -1, false);
                        j78Var.setOnColorClick(new ux1(this, j78Var, (byte) 21));
                        break;
                    case 11:
                        gg4 gg4Var = (gg4) view;
                        qg4Var.K = gg4Var;
                        gg4Var.setText(hg4Var.d);
                        si siVar = gg4Var.r;
                        siVar.setText(hg4Var.e);
                        siVar.setOnClickListener(hg4Var.c);
                        break;
                }
                return;
            }
            xf4 xf4Var = (xf4) view;
            boolean z4 = hg4Var.l;
            ImageView imageView = xf4Var.a;
            TextView textView = xf4Var.b;
            vsb.s(imageView, z4 ? xrb.q7 : xrb.o6, null, PorterDuff.Mode.MULTIPLY);
            vsb.X(textView, z4 ? xrb.p7 : xrb.q6, null);
            int i6 = hg4Var.k;
            String str3 = hg4Var.d;
            ImageView imageView2 = xf4Var.a;
            int i7 = xd6.a0 ? -1 : 1;
            if (i6 == 0) {
                imageView2.setVisibility(8);
            } else {
                imageView2.setVisibility(0);
                imageView2.setImageResource(i6);
            }
            if (xd6.a0) {
                ((ViewGroup.MarginLayoutParams) textView.getLayoutParams()).rightMargin = hl.M(i6 == 0 ? 24.0f : 72.0f);
            } else {
                ((ViewGroup.MarginLayoutParams) textView.getLayoutParams()).leftMargin = hl.M(i6 == 0 ? 24.0f : 72.0f);
            }
            textView.setText(str3);
            if (!z2 && i6 != 0) {
                z = true;
            }
            Boolean bool = xf4Var.e;
            if (bool == null || bool.booleanValue() != z) {
                xf4Var.e = Boolean.valueOf(z);
                if (xf4Var.c == i6) {
                    textView.clearAnimation();
                    textView.animate().translationX(z ? hl.M(i7 * (-7)) : 0.0f).setDuration(180L).setInterpolator(v43.h).start();
                } else {
                    textView.setTranslationX(z ? hl.M(i7 * (-7)) : 0.0f);
                }
            }
            xf4Var.d = z2;
            xf4Var.setWillNotDraw(!z2);
            xf4Var.c = i6;
        }
    }

    @Override // xa9
    public final ub9 x(ViewGroup viewGroup, int i) {
        trb trbVar;
        int i2;
        View view;
        int i3;
        View view2;
        int i4;
        int i5;
        trb trbVar2;
        trb trbVar3;
        Context context = this.d;
        qg4 qg4Var = this.e;
        switch (i) {
            case 0:
                view2 = new oh5(context, 22);
                view = view2;
                break;
            case 1:
                tec tecVar = new tec(context, 6, 0, false);
                tecVar.setSelfAsSavedMessages(true);
                view = tecVar;
                break;
            case 2:
                rqa rqaVar = (rqa) qg4Var.fragmentView;
                String M0 = xd6.M0(2131750689, null);
                trbVar = ((e) qg4Var).resourceProvider;
                lg4 lg4Var = new lg4(this.d, rqaVar, M0, false, 12, trbVar);
                qg4Var.L = lg4Var;
                lg4Var.r = false;
                lg4Var.s = true;
                zt3 zt3Var = lg4Var.b;
                zt3Var.getEditText().setEmojiColor(Integer.valueOf(qg4Var.getThemedColor(xrb.Fi)));
                zt3Var.setEmojiViewCacheType(25);
                zt3Var.setText(qg4Var.x);
                i2 = ((e) qg4Var).currentAccount;
                wl.r(i2, qg4Var.y);
                lu3 editText = zt3Var.getEditText();
                editText.addTextChangedListener(new gi());
                editText.addTextChangedListener(new b7(this, (byte) 23));
                editText.setPadding(hl.M(7.0f), editText.getPaddingTop(), editText.getPaddingRight(), editText.getPaddingBottom());
                zt3Var.getEditText().setImeOptions(268435462);
                view = lg4Var;
                break;
            case 3:
                view = new kga(context, (jl9) null);
                break;
            case 4:
                xf4 xf4Var = new xf4(context);
                xf4Var.d = true;
                xf4Var.e = null;
                ImageView imageView = new ImageView(context);
                xf4Var.a = imageView;
                imageView.setScaleType(ImageView.ScaleType.CENTER);
                xf4Var.addView(imageView, rwe.d(24, 24.0f, (xd6.a0 ? 5 : 3) | 16, 24.0f, 0.0f, 24.0f, 0.0f));
                TextView textView = new TextView(context);
                xf4Var.b = textView;
                textView.setTextSize(1, 16.0f);
                textView.setLines(1);
                textView.setSingleLine();
                int i6 = 24;
                if (xd6.a0) {
                    i3 = 24;
                    i6 = 0;
                } else {
                    i3 = 0;
                }
                textView.setPadding(i3, 0, i6, 0);
                textView.setGravity(xd6.a0 ? 5 : 3);
                boolean z = xd6.a0;
                xf4Var.addView(textView, rwe.d(-1, -2.0f, 23, z ? 0.0f : 72.0f, 0.0f, z ? 72.0f : 0.0f, 0.0f));
                view = xf4Var;
                break;
            case 5:
                zc zcVar = new zc(context, (byte) 22);
                s59 s59Var = new s59(context);
                zcVar.b = s59Var;
                s59Var.f(R.raw.filter_new, 100, 100, null);
                s59Var.setScaleType(ImageView.ScaleType.CENTER);
                s59Var.d();
                zcVar.addView(s59Var, rwe.d(100, 100.0f, 17, 0.0f, 0.0f, 0.0f, 0.0f));
                s59Var.setOnClickListener(new yh3(zcVar, (byte) 13));
                view2 = zcVar;
                view = view2;
                break;
            case 6:
            default:
                view = new fpb(context);
                break;
            case 7:
                i4 = ((e) qg4Var).currentAccount;
                view = new mg4(this, this.d, qg4Var, i4, qg4Var.r.a);
                break;
            case 8:
                view = new zf4(context);
                break;
            case 9:
                view = new fg4(qg4Var, context);
                break;
            case 10:
                Activity parentActivity = qg4Var.getParentActivity();
                i5 = ((e) qg4Var).currentAccount;
                trbVar2 = ((e) qg4Var).resourceProvider;
                view = new j78(2, i5, trbVar2, parentActivity);
                break;
            case 11:
                trbVar3 = ((e) qg4Var).resourceProvider;
                view = new gg4(context, trbVar3);
                break;
        }
        return new ba9(view);
    }

    @Override // xa9
    public final void y(ub9 ub9Var) {
        int i = ub9Var.f;
        if (i == 2 || i != 9) {
            return;
        }
        fg4 fg4Var = (fg4) ub9Var.a;
        qg4 qg4Var = this.e;
        fg4Var.e(hm.cloneSpans(qg4Var.x, -1, qg4Var.J.s.getPaint().getFontMetricsInt(), 0.5f), true);
    }

    @Override // xa9
    public final void z(ub9 ub9Var) {
        if (ub9Var.f == 2) {
            cu3 cu3Var = (cu3) ub9Var.a;
            cu3Var.b.k(true);
            cu3Var.b.d();
        }
    }
}
