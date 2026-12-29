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
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class fk4 extends ma {
    public final Context d;
    public final /* synthetic */ ik4 e;

    public fk4(ik4 ik4Var, Context context) {
        this.e = ik4Var;
        this.d = context;
    }

    @Override // bh9
    public final boolean D(ci9 ci9Var) {
        int i = ci9Var.f;
        return (i == 3 || i == 0 || i == 2 || i == 5 || i == 9 || i == 11) ? false : true;
    }

    @Override // gh9
    public final int b() {
        return this.e.T.size();
    }

    @Override // gh9
    public final int d(int i) {
        ak4 ak4Var = (ak4) this.e.T.get(i);
        if (ak4Var == null) {
            return 3;
        }
        return ak4Var.a;
    }

    @Override // gh9
    public final void t(ci9 ci9Var, int i) {
        String M0;
        int i2;
        ik4 ik4Var = this.e;
        ArrayList arrayList = ik4Var.T;
        ak4 ak4Var = (ak4) arrayList.get(i);
        if (ak4Var != null) {
            int i3 = i + 1;
            boolean z = false;
            boolean z2 = (i3 >= arrayList.size() || (i2 = ((ak4) arrayList.get(i3)).a) == 3 || i2 == 6) ? false : true;
            int i4 = ci9Var.f;
            View view = ci9Var.a;
            if (i4 == 0) {
                bm5 bm5Var = (bm5) view;
                boolean z3 = ak4Var.f;
                String str = ak4Var.d;
                if (z3) {
                    bm5Var.setText(ik4.M0(0, str, false));
                    return;
                } else {
                    bm5Var.setText(str);
                    return;
                }
            }
            if (i4 == 1) {
                q9f q9fVar = (q9f) view;
                String str2 = ak4Var.i;
                if (str2 != null) {
                    q9fVar.e(str2, ak4Var.d, null, z2);
                    return;
                }
                long j = ak4Var.h;
                if (j > 0) {
                    k2d b2 = ik4Var.getMessagesController().b2(Long.valueOf(j));
                    if (b2 != null) {
                        q9fVar.e(b2, null, b2.bot ? fj6.M0(2131753111, null) : b2.contact ? fj6.M0(2131750715, null) : fj6.M0(2131750642, null), z2);
                        return;
                    }
                    return;
                }
                bxb O0 = ik4Var.getMessagesController().O0(Long.valueOf(-j));
                if (O0 != null) {
                    if (qe2.Y(O0)) {
                        M0 = fj6.M0(2131751913, null);
                    } else if (O0.participants_count != 0) {
                        boolean V = qe2.V(O0);
                        int i5 = O0.participants_count;
                        M0 = V ? fj6.H(',', "Subscribers", i5) : fj6.H(',', "Members", i5);
                    } else {
                        M0 = !qe2.t0(O0) ? (!qe2.T(O0) || O0.megagroup) ? fj6.M0(2131748247, null) : fj6.M0(2131752258, null) : (!qe2.T(O0) || O0.megagroup) ? fj6.M0(2131748244, null) : fj6.M0(2131752247, null);
                    }
                    q9fVar.e(O0, null, M0, z2);
                    return;
                }
                return;
            }
            if (i4 != 4) {
                switch (i4) {
                    case 6:
                        ((fje) view).setText(ak4Var.d);
                        break;
                    case 7:
                        ((ck4) view).e(ak4Var.m, z2);
                        break;
                    case 8:
                        sj4 sj4Var = (sj4) view;
                        if (sj4Var.c != z2) {
                            sj4Var.c = z2;
                            sj4Var.setWillNotDraw(!z2);
                            break;
                        }
                        break;
                    case 9:
                        yj4 yj4Var = (yj4) view;
                        ik4Var.M = yj4Var;
                        yj4Var.e(nn.cloneSpans(ik4Var.x, -1, yj4Var.s.getPaint().getFontMetricsInt(), 0.5f), false);
                        ik4Var.M.d(ik4Var.getUserConfig().p() ? ik4Var.I : -1, false);
                        ik4Var.M.setText(fj6.M0(2131750540, null));
                        break;
                    case 10:
                        ie8 ie8Var = (ie8) view;
                        ie8Var.setCloseAsLock(!ik4Var.getUserConfig().p());
                        ie8Var.a(ik4Var.getUserConfig().p() ? ik4Var.I : -1, false);
                        ie8Var.setOnColorClick(new ox1(this, ie8Var, (byte) 23));
                        break;
                    case 11:
                        zj4 zj4Var = (zj4) view;
                        ik4Var.N = zj4Var;
                        zj4Var.setText(ak4Var.d);
                        ck ckVar = zj4Var.r;
                        ckVar.setText(ak4Var.e);
                        ckVar.setOnClickListener(ak4Var.c);
                        break;
                }
                return;
            }
            qj4 qj4Var = (qj4) view;
            boolean z4 = ak4Var.l;
            ImageView imageView = qj4Var.a;
            TextView textView = qj4Var.b;
            ane.s(imageView, z4 ? yle.k7 : yle.i6, null, PorterDuff.Mode.MULTIPLY);
            ane.X(textView, z4 ? yle.j7 : yle.k6, null);
            int i6 = ak4Var.k;
            String str3 = ak4Var.d;
            ImageView imageView2 = qj4Var.a;
            int i7 = fj6.a0 ? -1 : 1;
            if (i6 == 0) {
                imageView2.setVisibility(8);
            } else {
                imageView2.setVisibility(0);
                imageView2.setImageResource(i6);
            }
            if (fj6.a0) {
                ((ViewGroup.MarginLayoutParams) textView.getLayoutParams()).rightMargin = nm.M(i6 == 0 ? 24.0f : 72.0f);
            } else {
                ((ViewGroup.MarginLayoutParams) textView.getLayoutParams()).leftMargin = nm.M(i6 == 0 ? 24.0f : 72.0f);
            }
            textView.setText(str3);
            if (!z2 && i6 != 0) {
                z = true;
            }
            Boolean bool = qj4Var.e;
            if (bool == null || bool.booleanValue() != z) {
                qj4Var.e = Boolean.valueOf(z);
                if (qj4Var.c == i6) {
                    textView.clearAnimation();
                    textView.animate().translationX(z ? nm.M(i7 * (-7)) : 0.0f).setDuration(180L).setInterpolator(i63.h).start();
                } else {
                    textView.setTranslationX(z ? nm.M(i7 * (-7)) : 0.0f);
                }
            }
            qj4Var.d = z2;
            qj4Var.setWillNotDraw(!z2);
            qj4Var.c = i6;
        }
    }

    @Override // gh9
    public final ci9 x(ViewGroup viewGroup, int i) {
        ule uleVar;
        int i2;
        View view;
        int i3;
        int i4;
        int i5;
        ule uleVar2;
        ule uleVar3;
        Context context = this.d;
        ik4 ik4Var = this.e;
        switch (i) {
            case 0:
                view = new bm5(context, 22);
                break;
            case 1:
                q9f q9fVar = new q9f(context, 6, 0, false);
                q9fVar.setSelfAsSavedMessages(true);
                view = q9fVar;
                break;
            case 2:
                uwa uwaVar = (uwa) ik4Var.fragmentView;
                String M0 = fj6.M0(2131750655, null);
                uleVar = ((e) ik4Var).resourceProvider;
                dk4 dk4Var = new dk4(this.d, uwaVar, M0, false, 12, uleVar);
                ik4Var.O = dk4Var;
                dk4Var.r = false;
                dk4Var.s = true;
                bx3 bx3Var = dk4Var.b;
                bx3Var.getEditText().setEmojiColor(Integer.valueOf(ik4Var.getThemedColor(yle.xi)));
                bx3Var.setEmojiViewCacheType(25);
                bx3Var.setText(ik4Var.x);
                i2 = ((e) ik4Var).currentAccount;
                cn.r(i2, ik4Var.y);
                ox3 editText = bx3Var.getEditText();
                editText.addTextChangedListener(new rj());
                editText.addTextChangedListener(new u(this, (byte) 27));
                editText.setPadding(nm.M(7.0f), editText.getPaddingTop(), editText.getPaddingRight(), editText.getPaddingBottom());
                bx3Var.getEditText().setImeOptions(268435462);
                view = dk4Var;
                break;
            case 3:
                view = new tma(context, (y69) null);
                break;
            case 4:
                qj4 qj4Var = new qj4(context);
                qj4Var.d = true;
                qj4Var.e = null;
                ImageView imageView = new ImageView(context);
                qj4Var.a = imageView;
                imageView.setScaleType(ImageView.ScaleType.CENTER);
                qj4Var.addView(imageView, euh.d(24, 24.0f, (fj6.a0 ? 5 : 3) | 16, 24.0f, 0.0f, 24.0f, 0.0f));
                TextView textView = new TextView(context);
                qj4Var.b = textView;
                textView.setTextSize(1, 16.0f);
                textView.setLines(1);
                textView.setSingleLine();
                int i6 = 24;
                if (fj6.a0) {
                    i3 = 24;
                    i6 = 0;
                } else {
                    i3 = 0;
                }
                textView.setPadding(i3, 0, i6, 0);
                textView.setGravity(fj6.a0 ? 5 : 3);
                boolean z = fj6.a0;
                qj4Var.addView(textView, euh.d(-1, -2.0f, 23, z ? 0.0f : 72.0f, 0.0f, z ? 72.0f : 0.0f, 0.0f));
                view = qj4Var;
                break;
            case 5:
                ie ieVar = new ie(context, (byte) 23);
                lc9 lc9Var = new lc9(context);
                ieVar.b = lc9Var;
                lc9Var.f(R.raw.filter_new, 100, 100, null);
                lc9Var.setScaleType(ImageView.ScaleType.CENTER);
                lc9Var.d();
                ieVar.addView(lc9Var, euh.d(100, 100.0f, 17, 0.0f, 0.0f, 0.0f, 0.0f));
                lc9Var.setOnClickListener(new uh3(ieVar, (byte) 15));
                view = ieVar;
                break;
            case 6:
            default:
                view = new fje(context);
                break;
            case 7:
                i4 = ((e) ik4Var).currentAccount;
                view = new ek4(this, this.d, ik4Var, i4, ik4Var.r.a);
                break;
            case 8:
                view = new sj4(context);
                break;
            case 9:
                view = new yj4(ik4Var, context);
                break;
            case 10:
                Activity parentActivity = ik4Var.getParentActivity();
                i5 = ((e) ik4Var).currentAccount;
                uleVar2 = ((e) ik4Var).resourceProvider;
                view = new ie8(2, i5, uleVar2, parentActivity);
                break;
            case 11:
                uleVar3 = ((e) ik4Var).resourceProvider;
                view = new zj4(context, uleVar3);
                break;
        }
        return new mg9(view);
    }

    @Override // gh9
    public final void y(ci9 ci9Var) {
        int i = ci9Var.f;
        if (i == 2 || i != 9) {
            return;
        }
        yj4 yj4Var = (yj4) ci9Var.a;
        ik4 ik4Var = this.e;
        yj4Var.e(nn.cloneSpans(ik4Var.x, -1, ik4Var.M.s.getPaint().getFontMetricsInt(), 0.5f), true);
    }

    @Override // gh9
    public final void z(ci9 ci9Var) {
        if (ci9Var.f == 2) {
            ex3 ex3Var = (ex3) ci9Var.a;
            ex3Var.b.m(true);
            ex3Var.b.l();
        }
    }
}
