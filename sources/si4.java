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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class si4 extends na {
    public final Context d;
    public final /* synthetic */ vi4 e;

    public si4(vi4 vi4Var, Context context) {
        this.e = vi4Var;
        this.d = context;
    }

    @Override // be9
    public final boolean D(ef9 ef9Var) {
        int i = ef9Var.f;
        return (i == 3 || i == 0 || i == 2 || i == 5 || i == 9 || i == 11) ? false : true;
    }

    @Override // ie9
    public final int b() {
        return this.e.Q.size();
    }

    @Override // ie9
    public final int d(int i) {
        mi4 mi4Var = (mi4) this.e.Q.get(i);
        if (mi4Var == null) {
            return 3;
        }
        return mi4Var.a;
    }

    @Override // ie9
    public final void t(ef9 ef9Var, int i) {
        String M0;
        int i2;
        vi4 vi4Var = this.e;
        ArrayList arrayList = vi4Var.Q;
        mi4 mi4Var = (mi4) arrayList.get(i);
        if (mi4Var != null) {
            int i3 = i + 1;
            boolean z = false;
            boolean z2 = (i3 >= arrayList.size() || (i2 = ((mi4) arrayList.get(i3)).a) == 3 || i2 == 6) ? false : true;
            int i4 = ef9Var.f;
            View view = ef9Var.a;
            if (i4 == 0) {
                vj5 vj5Var = (vj5) view;
                boolean z3 = mi4Var.f;
                String str = mi4Var.d;
                if (z3) {
                    vj5Var.setText(vi4.E0(0, str, false));
                    return;
                } else {
                    vj5Var.setText(str);
                    return;
                }
            }
            if (i4 == 1) {
                ric ricVar = (ric) view;
                String str2 = mi4Var.i;
                if (str2 != null) {
                    ricVar.d(str2, mi4Var.d, null, z2);
                    return;
                }
                long j = mi4Var.h;
                if (j > 0) {
                    TLRPC.User X1 = vi4Var.getMessagesController().X1(Long.valueOf(j));
                    if (X1 != null) {
                        ricVar.d(X1, null, X1.bot ? fg6.M0(2131753142, null) : X1.contact ? fg6.M0(2131750750, null) : fg6.M0(2131750677, null), z2);
                        return;
                    }
                    return;
                }
                TLRPC.Chat M02 = vi4Var.getMessagesController().M0(Long.valueOf(-j));
                if (M02 != null) {
                    if (se2.Y(M02)) {
                        M0 = fg6.M0(2131751948, null);
                    } else if (M02.participants_count != 0) {
                        boolean V = se2.V(M02);
                        int i5 = M02.participants_count;
                        M0 = V ? fg6.H(',', "Subscribers", i5) : fg6.H(',', "Members", i5);
                    } else {
                        M0 = !se2.t0(M02) ? (!se2.T(M02) || M02.megagroup) ? fg6.M0(2131748385, null) : fg6.M0(2131752292, null) : (!se2.T(M02) || M02.megagroup) ? fg6.M0(2131748382, null) : fg6.M0(2131752281, null);
                    }
                    ricVar.d(M02, null, M0, z2);
                    return;
                }
                return;
            }
            if (i4 != 4) {
                switch (i4) {
                    case 6:
                        ((atb) view).setText(mi4Var.d);
                        break;
                    case 7:
                        ((pi4) view).e(mi4Var.m, z2);
                        break;
                    case 8:
                        di4 di4Var = (di4) view;
                        if (di4Var.c != z2) {
                            di4Var.c = z2;
                            di4Var.setWillNotDraw(!z2);
                            break;
                        }
                        break;
                    case 9:
                        ki4 ki4Var = (ki4) view;
                        vi4Var.J = ki4Var;
                        ki4Var.e(um.cloneSpans(vi4Var.x, -1, ki4Var.s.getPaint().getFontMetricsInt(), 0.5f), false);
                        vi4Var.J.d(vi4Var.getUserConfig().p() ? vi4Var.F : -1, false);
                        vi4Var.J.setText(fg6.M0(2131750575, null));
                        break;
                    case 10:
                        sa8 sa8Var = (sa8) view;
                        sa8Var.setCloseAsLock(!vi4Var.getUserConfig().p());
                        sa8Var.a(vi4Var.getUserConfig().p() ? vi4Var.F : -1, false);
                        sa8Var.setOnColorClick(new yy1(this, sa8Var, (byte) 21));
                        break;
                    case 11:
                        li4 li4Var = (li4) view;
                        vi4Var.K = li4Var;
                        li4Var.setText(mi4Var.d);
                        gj gjVar = li4Var.r;
                        gjVar.setText(mi4Var.e);
                        gjVar.setOnClickListener(mi4Var.c);
                        break;
                }
                return;
            }
            bi4 bi4Var = (bi4) view;
            boolean z4 = mi4Var.l;
            ImageView imageView = bi4Var.a;
            TextView textView = bi4Var.b;
            qwb.s(imageView, z4 ? svb.q7 : svb.o6, null, PorterDuff.Mode.MULTIPLY);
            qwb.X(textView, z4 ? svb.p7 : svb.q6, null);
            int i6 = mi4Var.k;
            String str3 = mi4Var.d;
            ImageView imageView2 = bi4Var.a;
            int i7 = fg6.a0 ? -1 : 1;
            if (i6 == 0) {
                imageView2.setVisibility(8);
            } else {
                imageView2.setVisibility(0);
                imageView2.setImageResource(i6);
            }
            if (fg6.a0) {
                ((ViewGroup.MarginLayoutParams) textView.getLayoutParams()).rightMargin = ul.M(i6 == 0 ? 24.0f : 72.0f);
            } else {
                ((ViewGroup.MarginLayoutParams) textView.getLayoutParams()).leftMargin = ul.M(i6 == 0 ? 24.0f : 72.0f);
            }
            textView.setText(str3);
            if (!z2 && i6 != 0) {
                z = true;
            }
            Boolean bool = bi4Var.e;
            if (bool == null || bool.booleanValue() != z) {
                bi4Var.e = Boolean.valueOf(z);
                if (bi4Var.c == i6) {
                    textView.clearAnimation();
                    textView.animate().translationX(z ? ul.M(i7 * (-7)) : 0.0f).setDuration(180L).setInterpolator(n63.h).start();
                } else {
                    textView.setTranslationX(z ? ul.M(i7 * (-7)) : 0.0f);
                }
            }
            bi4Var.d = z2;
            bi4Var.setWillNotDraw(!z2);
            bi4Var.c = i6;
        }
    }

    @Override // ie9
    public final ef9 x(ViewGroup viewGroup, int i) {
        nvb nvbVar;
        int i2;
        View view;
        int i3;
        View view2;
        int i4;
        int i5;
        nvb nvbVar2;
        nvb nvbVar3;
        Context context = this.d;
        vi4 vi4Var = this.e;
        switch (i) {
            case 0:
                view2 = new vj5(context, 22);
                view = view2;
                break;
            case 1:
                ric ricVar = new ric(context, 6, 0, false);
                ricVar.setSelfAsSavedMessages(true);
                view = ricVar;
                break;
            case 2:
                kua kuaVar = (kua) vi4Var.fragmentView;
                String M0 = fg6.M0(2131750690, null);
                nvbVar = ((e) vi4Var).resourceProvider;
                qi4 qi4Var = new qi4(this.d, kuaVar, M0, false, 12, nvbVar);
                vi4Var.L = qi4Var;
                qi4Var.r = false;
                qi4Var.s = true;
                tv3 tv3Var = qi4Var.b;
                tv3Var.getEditText().setEmojiColor(Integer.valueOf(vi4Var.getThemedColor(svb.Di)));
                tv3Var.setEmojiViewCacheType(25);
                tv3Var.setText(vi4Var.x);
                i2 = ((e) vi4Var).currentAccount;
                jm.r(i2, vi4Var.y);
                fw3 editText = tv3Var.getEditText();
                editText.addTextChangedListener(new ui());
                editText.addTextChangedListener(new d7(this, (byte) 23));
                editText.setPadding(ul.M(7.0f), editText.getPaddingTop(), editText.getPaddingRight(), editText.getPaddingBottom());
                tv3Var.getEditText().setImeOptions(268435462);
                view = qi4Var;
                break;
            case 3:
                view = new xja(context, (to9) null);
                break;
            case 4:
                bi4 bi4Var = new bi4(context);
                bi4Var.d = true;
                bi4Var.e = null;
                ImageView imageView = new ImageView(context);
                bi4Var.a = imageView;
                imageView.setScaleType(ImageView.ScaleType.CENTER);
                bi4Var.addView(imageView, n0f.d(24, 24.0f, (fg6.a0 ? 5 : 3) | 16, 24.0f, 0.0f, 24.0f, 0.0f));
                TextView textView = new TextView(context);
                bi4Var.b = textView;
                textView.setTextSize(1, 16.0f);
                textView.setLines(1);
                textView.setSingleLine();
                int i6 = 24;
                if (fg6.a0) {
                    i3 = 24;
                    i6 = 0;
                } else {
                    i3 = 0;
                }
                textView.setPadding(i3, 0, i6, 0);
                textView.setGravity(fg6.a0 ? 5 : 3);
                boolean z = fg6.a0;
                bi4Var.addView(textView, n0f.d(-1, -2.0f, 23, z ? 0.0f : 72.0f, 0.0f, z ? 72.0f : 0.0f, 0.0f));
                view = bi4Var;
                break;
            case 5:
                ld ldVar = new ld(context, (byte) 22);
                g99 g99Var = new g99(context);
                ldVar.b = g99Var;
                g99Var.f(R.raw.filter_new, 100, 100, null);
                g99Var.setScaleType(ImageView.ScaleType.CENTER);
                g99Var.d();
                ldVar.addView(g99Var, n0f.d(100, 100.0f, 17, 0.0f, 0.0f, 0.0f, 0.0f));
                g99Var.setOnClickListener(new qj3(ldVar, (byte) 13));
                view2 = ldVar;
                view = view2;
                break;
            case 6:
            default:
                view = new atb(context);
                break;
            case 7:
                i4 = ((e) vi4Var).currentAccount;
                view = new ri4(this, this.d, vi4Var, i4, vi4Var.r.a);
                break;
            case 8:
                view = new di4(context);
                break;
            case 9:
                view = new ki4(vi4Var, context);
                break;
            case 10:
                Activity parentActivity = vi4Var.getParentActivity();
                i5 = ((e) vi4Var).currentAccount;
                nvbVar2 = ((e) vi4Var).resourceProvider;
                view = new sa8(2, i5, nvbVar2, parentActivity);
                break;
            case 11:
                nvbVar3 = ((e) vi4Var).resourceProvider;
                view = new li4(context, nvbVar3);
                break;
        }
        return new md9(view);
    }

    @Override // ie9
    public final void y(ef9 ef9Var) {
        int i = ef9Var.f;
        if (i == 2 || i != 9) {
            return;
        }
        ki4 ki4Var = (ki4) ef9Var.a;
        vi4 vi4Var = this.e;
        ki4Var.e(um.cloneSpans(vi4Var.x, -1, vi4Var.J.s.getPaint().getFontMetricsInt(), 0.5f), true);
    }

    @Override // ie9
    public final void z(ef9 ef9Var) {
        if (ef9Var.f == 2) {
            wv3 wv3Var = (wv3) ef9Var.a;
            wv3Var.b.m(true);
            wv3Var.b.l();
        }
    }
}
