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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class hj4 extends oa {
    public final Context d;
    public final /* synthetic */ kj4 e;

    public hj4(kj4 kj4Var, Context context) {
        this.e = kj4Var;
        this.d = context;
    }

    @Override // ai9
    public final boolean D(cj9 cj9Var) {
        int i = cj9Var.f;
        return (i == 3 || i == 0 || i == 2 || i == 5 || i == 9 || i == 11) ? false : true;
    }

    @Override // gi9
    public final int b() {
        return this.e.Q.size();
    }

    @Override // gi9
    public final int d(int i) {
        cj4 cj4Var = (cj4) this.e.Q.get(i);
        if (cj4Var == null) {
            return 3;
        }
        return cj4Var.a;
    }

    @Override // gi9
    public final void t(cj9 cj9Var, int i) {
        String M0;
        int i2;
        kj4 kj4Var = this.e;
        ArrayList arrayList = kj4Var.Q;
        cj4 cj4Var = (cj4) arrayList.get(i);
        if (cj4Var != null) {
            int i3 = i + 1;
            boolean z = false;
            boolean z2 = (i3 >= arrayList.size() || (i2 = ((cj4) arrayList.get(i3)).a) == 3 || i2 == 6) ? false : true;
            int i4 = cj9Var.f;
            View view = cj9Var.a;
            if (i4 == 0) {
                jm5 jm5Var = (jm5) view;
                boolean z3 = cj4Var.f;
                String str = cj4Var.d;
                if (z3) {
                    jm5Var.setText(kj4.F0(0, str, false));
                    return;
                } else {
                    jm5Var.setText(str);
                    return;
                }
            }
            if (i4 == 1) {
                wnc wncVar = (wnc) view;
                String str2 = cj4Var.i;
                if (str2 != null) {
                    wncVar.d(str2, cj4Var.d, null, z2);
                    return;
                }
                long j = cj4Var.h;
                if (j > 0) {
                    TLRPC.User Z1 = kj4Var.getMessagesController().Z1(Long.valueOf(j));
                    if (Z1 != null) {
                        wncVar.d(Z1, null, Z1.bot ? wi6.M0(2131753143, null) : Z1.contact ? wi6.M0(2131750748, null) : wi6.M0(2131750675, null), z2);
                        return;
                    }
                    return;
                }
                TLRPC.Chat M02 = kj4Var.getMessagesController().M0(Long.valueOf(-j));
                if (M02 != null) {
                    if (bf2.Y(M02)) {
                        M0 = wi6.M0(2131751946, null);
                    } else if (M02.participants_count != 0) {
                        boolean V = bf2.V(M02);
                        int i5 = M02.participants_count;
                        M0 = V ? wi6.H(',', "Subscribers", i5) : wi6.H(',', "Members", i5);
                    } else {
                        M0 = !bf2.t0(M02) ? (!bf2.T(M02) || M02.megagroup) ? wi6.M0(2131748310, null) : wi6.M0(2131752290, null) : (!bf2.T(M02) || M02.megagroup) ? wi6.M0(2131748307, null) : wi6.M0(2131752279, null);
                    }
                    wncVar.d(M02, null, M0, z2);
                    return;
                }
                return;
            }
            if (i4 != 4) {
                switch (i4) {
                    case 6:
                        ((wxb) view).setText(cj4Var.d);
                        break;
                    case 7:
                        ((ej4) view).e(cj4Var.m, z2);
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
                        aj4 aj4Var = (aj4) view;
                        kj4Var.J = aj4Var;
                        aj4Var.e(bn.cloneSpans(kj4Var.x, -1, aj4Var.s.getPaint().getFontMetricsInt(), 0.5f), false);
                        kj4Var.J.d(kj4Var.getUserConfig().p() ? kj4Var.F : -1, false);
                        kj4Var.J.setText(wi6.M0(2131750573, null));
                        break;
                    case 10:
                        ke8 ke8Var = (ke8) view;
                        ke8Var.setCloseAsLock(!kj4Var.getUserConfig().p());
                        ke8Var.a(kj4Var.getUserConfig().p() ? kj4Var.F : -1, false);
                        ke8Var.setOnColorClick(new nx1(this, ke8Var, (byte) 23));
                        break;
                    case 11:
                        bj4 bj4Var = (bj4) view;
                        kj4Var.K = bj4Var;
                        bj4Var.setText(cj4Var.d);
                        mj mjVar = bj4Var.r;
                        mjVar.setText(cj4Var.e);
                        mjVar.setOnClickListener(cj4Var.c);
                        break;
                }
                return;
            }
            ri4 ri4Var = (ri4) view;
            boolean z4 = cj4Var.l;
            ImageView imageView = ri4Var.a;
            TextView textView = ri4Var.b;
            r1c.s(imageView, z4 ? p0c.k7 : p0c.i6, null, PorterDuff.Mode.MULTIPLY);
            r1c.X(textView, z4 ? p0c.j7 : p0c.k6, null);
            int i6 = cj4Var.k;
            String str3 = cj4Var.d;
            ImageView imageView2 = ri4Var.a;
            int i7 = wi6.a0 ? -1 : 1;
            if (i6 == 0) {
                imageView2.setVisibility(8);
            } else {
                imageView2.setVisibility(0);
                imageView2.setImageResource(i6);
            }
            if (wi6.a0) {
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
                    textView.animate().translationX(z ? bm.M(i7 * (-7)) : 0.0f).setDuration(180L).setInterpolator(a73.h).start();
                } else {
                    textView.setTranslationX(z ? bm.M(i7 * (-7)) : 0.0f);
                }
            }
            ri4Var.d = z2;
            ri4Var.setWillNotDraw(!z2);
            ri4Var.c = i6;
        }
    }

    @Override // gi9
    public final cj9 x(ViewGroup viewGroup, int i) {
        k0c k0cVar;
        int i2;
        View view;
        int i3;
        View view2;
        int i4;
        int i5;
        k0c k0cVar2;
        k0c k0cVar3;
        Context context = this.d;
        kj4 kj4Var = this.e;
        switch (i) {
            case 0:
                view2 = new jm5(context, 22);
                view = view2;
                break;
            case 1:
                wnc wncVar = new wnc(context, 6, 0, false);
                wncVar.setSelfAsSavedMessages(true);
                view = wncVar;
                break;
            case 2:
                oya oyaVar = (oya) kj4Var.fragmentView;
                String M0 = wi6.M0(2131750688, null);
                k0cVar = ((e) kj4Var).resourceProvider;
                fj4 fj4Var = new fj4(this.d, oyaVar, M0, false, 12, k0cVar);
                kj4Var.L = fj4Var;
                fj4Var.r = false;
                fj4Var.s = true;
                nw3 nw3Var = fj4Var.b;
                nw3Var.getEditText().setEmojiColor(Integer.valueOf(kj4Var.getThemedColor(p0c.xi)));
                nw3Var.setEmojiViewCacheType(25);
                nw3Var.setText(kj4Var.x);
                i2 = ((e) kj4Var).currentAccount;
                qm.r(i2, kj4Var.y);
                zw3 editText = nw3Var.getEditText();
                editText.addTextChangedListener(new aj());
                editText.addTextChangedListener(new d7(this, (byte) 22));
                editText.setPadding(bm.M(7.0f), editText.getPaddingTop(), editText.getPaddingRight(), editText.getPaddingBottom());
                nw3Var.getEditText().setImeOptions(268435462);
                view = fj4Var;
                break;
            case 3:
                view = new aoa(context, (nu9) null);
                break;
            case 4:
                ri4 ri4Var = new ri4(context);
                ri4Var.d = true;
                ri4Var.e = null;
                ImageView imageView = new ImageView(context);
                ri4Var.a = imageView;
                imageView.setScaleType(ImageView.ScaleType.CENTER);
                ri4Var.addView(imageView, o6f.d(24, 24.0f, (wi6.a0 ? 5 : 3) | 16, 24.0f, 0.0f, 24.0f, 0.0f));
                TextView textView = new TextView(context);
                ri4Var.b = textView;
                textView.setTextSize(1, 16.0f);
                textView.setLines(1);
                textView.setSingleLine();
                int i6 = 24;
                if (wi6.a0) {
                    i3 = 24;
                    i6 = 0;
                } else {
                    i3 = 0;
                }
                textView.setPadding(i3, 0, i6, 0);
                textView.setGravity(wi6.a0 ? 5 : 3);
                boolean z = wi6.a0;
                ri4Var.addView(textView, o6f.d(-1, -2.0f, 23, z ? 0.0f : 72.0f, 0.0f, z ? 72.0f : 0.0f, 0.0f));
                view = ri4Var;
                break;
            case 5:
                kd kdVar = new kd(context, (byte) 22);
                fd9 fd9Var = new fd9(context);
                kdVar.b = fd9Var;
                fd9Var.f(R.raw.filter_new, 100, 100, null);
                fd9Var.setScaleType(ImageView.ScaleType.CENTER);
                fd9Var.d();
                kdVar.addView(fd9Var, o6f.d(100, 100.0f, 17, 0.0f, 0.0f, 0.0f, 0.0f));
                fd9Var.setOnClickListener(new th3(kdVar, (byte) 14));
                view2 = kdVar;
                view = view2;
                break;
            case 6:
            default:
                view = new wxb(context);
                break;
            case 7:
                i4 = ((e) kj4Var).currentAccount;
                view = new gj4(this, this.d, kj4Var, i4, kj4Var.r.a);
                break;
            case 8:
                view = new ti4(context);
                break;
            case 9:
                view = new aj4(kj4Var, context);
                break;
            case 10:
                Activity parentActivity = kj4Var.getParentActivity();
                i5 = ((e) kj4Var).currentAccount;
                k0cVar2 = ((e) kj4Var).resourceProvider;
                view = new ke8(2, i5, k0cVar2, parentActivity);
                break;
            case 11:
                k0cVar3 = ((e) kj4Var).resourceProvider;
                view = new bj4(context, k0cVar3);
                break;
        }
        return new lh9(view);
    }

    @Override // gi9
    public final void y(cj9 cj9Var) {
        int i = cj9Var.f;
        if (i == 2 || i != 9) {
            return;
        }
        aj4 aj4Var = (aj4) cj9Var.a;
        kj4 kj4Var = this.e;
        aj4Var.e(bn.cloneSpans(kj4Var.x, -1, kj4Var.J.s.getPaint().getFontMetricsInt(), 0.5f), true);
    }

    @Override // gi9
    public final void z(cj9 cj9Var) {
        if (cj9Var.f == 2) {
            qw3 qw3Var = (qw3) cj9Var.a;
            qw3Var.b.m(true);
            qw3Var.b.l();
        }
    }
}
