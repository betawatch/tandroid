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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class kj4 extends oa {
    public final Context d;
    public final /* synthetic */ nj4 e;

    public kj4(nj4 nj4Var, Context context) {
        this.e = nj4Var;
        this.d = context;
    }

    @Override // dg9
    public final boolean D(fh9 fh9Var) {
        int i = fh9Var.f;
        return (i == 3 || i == 0 || i == 2 || i == 5 || i == 9 || i == 11) ? false : true;
    }

    @Override // jg9
    public final int b() {
        return this.e.Q.size();
    }

    @Override // jg9
    public final int d(int i) {
        ej4 ej4Var = (ej4) this.e.Q.get(i);
        if (ej4Var == null) {
            return 3;
        }
        return ej4Var.a;
    }

    @Override // jg9
    public final void t(fh9 fh9Var, int i) {
        String M0;
        int i2;
        nj4 nj4Var = this.e;
        ArrayList arrayList = nj4Var.Q;
        ej4 ej4Var = (ej4) arrayList.get(i);
        if (ej4Var != null) {
            int i3 = i + 1;
            boolean z = false;
            boolean z2 = (i3 >= arrayList.size() || (i2 = ((ej4) arrayList.get(i3)).a) == 3 || i2 == 6) ? false : true;
            int i4 = fh9Var.f;
            View view = fh9Var.a;
            if (i4 == 0) {
                wl5 wl5Var = (wl5) view;
                boolean z3 = ej4Var.f;
                String str = ej4Var.d;
                if (z3) {
                    wl5Var.setText(nj4.F0(0, str, false));
                    return;
                } else {
                    wl5Var.setText(str);
                    return;
                }
            }
            if (i4 == 1) {
                clc clcVar = (clc) view;
                String str2 = ej4Var.i;
                if (str2 != null) {
                    clcVar.d(str2, ej4Var.d, null, z2);
                    return;
                }
                long j = ej4Var.h;
                if (j > 0) {
                    TLRPC.User X1 = nj4Var.getMessagesController().X1(Long.valueOf(j));
                    if (X1 != null) {
                        clcVar.d(X1, null, X1.bot ? ii6.M0(2131753143, null) : X1.contact ? ii6.M0(2131750751, null) : ii6.M0(2131750678, null), z2);
                        return;
                    }
                    return;
                }
                TLRPC.Chat M02 = nj4Var.getMessagesController().M0(Long.valueOf(-j));
                if (M02 != null) {
                    if (bf2.Y(M02)) {
                        M0 = ii6.M0(2131751949, null);
                    } else if (M02.participants_count != 0) {
                        boolean V = bf2.V(M02);
                        int i5 = M02.participants_count;
                        M0 = V ? ii6.H(',', "Subscribers", i5) : ii6.H(',', "Members", i5);
                    } else {
                        M0 = !bf2.t0(M02) ? (!bf2.T(M02) || M02.megagroup) ? ii6.M0(2131748359, null) : ii6.M0(2131752293, null) : (!bf2.T(M02) || M02.megagroup) ? ii6.M0(2131748356, null) : ii6.M0(2131752282, null);
                    }
                    clcVar.d(M02, null, M0, z2);
                    return;
                }
                return;
            }
            if (i4 != 4) {
                switch (i4) {
                    case 6:
                        ((ovb) view).setText(ej4Var.d);
                        break;
                    case 7:
                        ((hj4) view).e(ej4Var.m, z2);
                        break;
                    case 8:
                        wi4 wi4Var = (wi4) view;
                        if (wi4Var.c != z2) {
                            wi4Var.c = z2;
                            wi4Var.setWillNotDraw(!z2);
                            break;
                        }
                        break;
                    case 9:
                        cj4 cj4Var = (cj4) view;
                        nj4Var.J = cj4Var;
                        cj4Var.e(bn.cloneSpans(nj4Var.x, -1, cj4Var.s.getPaint().getFontMetricsInt(), 0.5f), false);
                        nj4Var.J.d(nj4Var.getUserConfig().p() ? nj4Var.F : -1, false);
                        nj4Var.J.setText(ii6.M0(2131750576, null));
                        break;
                    case 10:
                        uc8 uc8Var = (uc8) view;
                        uc8Var.setCloseAsLock(!nj4Var.getUserConfig().p());
                        uc8Var.a(nj4Var.getUserConfig().p() ? nj4Var.F : -1, false);
                        uc8Var.setOnColorClick(new ux1(this, uc8Var, (byte) 22));
                        break;
                    case 11:
                        dj4 dj4Var = (dj4) view;
                        nj4Var.K = dj4Var;
                        dj4Var.setText(ej4Var.d);
                        mj mjVar = dj4Var.r;
                        mjVar.setText(ej4Var.e);
                        mjVar.setOnClickListener(ej4Var.c);
                        break;
                }
                return;
            }
            ui4 ui4Var = (ui4) view;
            boolean z4 = ej4Var.l;
            ImageView imageView = ui4Var.a;
            TextView textView = ui4Var.b;
            gzb.s(imageView, z4 ? eyb.k7 : eyb.i6, null, PorterDuff.Mode.MULTIPLY);
            gzb.X(textView, z4 ? eyb.j7 : eyb.k6, null);
            int i6 = ej4Var.k;
            String str3 = ej4Var.d;
            ImageView imageView2 = ui4Var.a;
            int i7 = ii6.a0 ? -1 : 1;
            if (i6 == 0) {
                imageView2.setVisibility(8);
            } else {
                imageView2.setVisibility(0);
                imageView2.setImageResource(i6);
            }
            if (ii6.a0) {
                ((ViewGroup.MarginLayoutParams) textView.getLayoutParams()).rightMargin = bm.M(i6 == 0 ? 24.0f : 72.0f);
            } else {
                ((ViewGroup.MarginLayoutParams) textView.getLayoutParams()).leftMargin = bm.M(i6 == 0 ? 24.0f : 72.0f);
            }
            textView.setText(str3);
            if (!z2 && i6 != 0) {
                z = true;
            }
            Boolean bool = ui4Var.e;
            if (bool == null || bool.booleanValue() != z) {
                ui4Var.e = Boolean.valueOf(z);
                if (ui4Var.c == i6) {
                    textView.clearAnimation();
                    textView.animate().translationX(z ? bm.M(i7 * (-7)) : 0.0f).setDuration(180L).setInterpolator(f73.h).start();
                } else {
                    textView.setTranslationX(z ? bm.M(i7 * (-7)) : 0.0f);
                }
            }
            ui4Var.d = z2;
            ui4Var.setWillNotDraw(!z2);
            ui4Var.c = i6;
        }
    }

    @Override // jg9
    public final fh9 x(ViewGroup viewGroup, int i) {
        ayb aybVar;
        int i2;
        View view;
        int i3;
        View view2;
        int i4;
        int i5;
        ayb aybVar2;
        ayb aybVar3;
        Context context = this.d;
        nj4 nj4Var = this.e;
        switch (i) {
            case 0:
                view2 = new wl5(context, 22);
                view = view2;
                break;
            case 1:
                clc clcVar = new clc(context, 6, 0, false);
                clcVar.setSelfAsSavedMessages(true);
                view = clcVar;
                break;
            case 2:
                nwa nwaVar = (nwa) nj4Var.fragmentView;
                String M0 = ii6.M0(2131750691, null);
                aybVar = ((e) nj4Var).resourceProvider;
                ij4 ij4Var = new ij4(this.d, nwaVar, M0, false, 12, aybVar);
                nj4Var.L = ij4Var;
                ij4Var.r = false;
                ij4Var.s = true;
                mw3 mw3Var = ij4Var.b;
                mw3Var.getEditText().setEmojiColor(Integer.valueOf(nj4Var.getThemedColor(eyb.xi)));
                mw3Var.setEmojiViewCacheType(25);
                mw3Var.setText(nj4Var.x);
                i2 = ((e) nj4Var).currentAccount;
                qm.r(i2, nj4Var.y);
                yw3 editText = mw3Var.getEditText();
                editText.addTextChangedListener(new aj());
                editText.addTextChangedListener(new d7(this, (byte) 22));
                editText.setPadding(bm.M(7.0f), editText.getPaddingTop(), editText.getPaddingRight(), editText.getPaddingBottom());
                mw3Var.getEditText().setImeOptions(268435462);
                view = ij4Var;
                break;
            case 3:
                view = new ama(context, (qs9) null);
                break;
            case 4:
                ui4 ui4Var = new ui4(context);
                ui4Var.d = true;
                ui4Var.e = null;
                ImageView imageView = new ImageView(context);
                ui4Var.a = imageView;
                imageView.setScaleType(ImageView.ScaleType.CENTER);
                ui4Var.addView(imageView, j3f.d(24, 24.0f, (ii6.a0 ? 5 : 3) | 16, 24.0f, 0.0f, 24.0f, 0.0f));
                TextView textView = new TextView(context);
                ui4Var.b = textView;
                textView.setTextSize(1, 16.0f);
                textView.setLines(1);
                textView.setSingleLine();
                int i6 = 24;
                if (ii6.a0) {
                    i3 = 24;
                    i6 = 0;
                } else {
                    i3 = 0;
                }
                textView.setPadding(i3, 0, i6, 0);
                textView.setGravity(ii6.a0 ? 5 : 3);
                boolean z = ii6.a0;
                ui4Var.addView(textView, j3f.d(-1, -2.0f, 23, z ? 0.0f : 72.0f, 0.0f, z ? 72.0f : 0.0f, 0.0f));
                view = ui4Var;
                break;
            case 5:
                kd kdVar = new kd(context, (byte) 22);
                hb9 hb9Var = new hb9(context);
                kdVar.b = hb9Var;
                hb9Var.f(R.raw.filter_new, 100, 100, null);
                hb9Var.setScaleType(ImageView.ScaleType.CENTER);
                hb9Var.d();
                kdVar.addView(hb9Var, j3f.d(100, 100.0f, 17, 0.0f, 0.0f, 0.0f, 0.0f));
                hb9Var.setOnClickListener(new vh3(kdVar, (byte) 14));
                view2 = kdVar;
                view = view2;
                break;
            case 6:
            default:
                view = new ovb(context);
                break;
            case 7:
                i4 = ((e) nj4Var).currentAccount;
                view = new jj4(this, this.d, nj4Var, i4, nj4Var.r.a);
                break;
            case 8:
                view = new wi4(context);
                break;
            case 9:
                view = new cj4(nj4Var, context);
                break;
            case 10:
                Activity parentActivity = nj4Var.getParentActivity();
                i5 = ((e) nj4Var).currentAccount;
                aybVar2 = ((e) nj4Var).resourceProvider;
                view = new uc8(2, i5, aybVar2, parentActivity);
                break;
            case 11:
                aybVar3 = ((e) nj4Var).resourceProvider;
                view = new dj4(context, aybVar3);
                break;
        }
        return new of9(view);
    }

    @Override // jg9
    public final void y(fh9 fh9Var) {
        int i = fh9Var.f;
        if (i == 2 || i != 9) {
            return;
        }
        cj4 cj4Var = (cj4) fh9Var.a;
        nj4 nj4Var = this.e;
        cj4Var.e(bn.cloneSpans(nj4Var.x, -1, nj4Var.J.s.getPaint().getFontMetricsInt(), 0.5f), true);
    }

    @Override // jg9
    public final void z(fh9 fh9Var) {
        if (fh9Var.f == 2) {
            pw3 pw3Var = (pw3) fh9Var.a;
            pw3Var.b.m(true);
            pw3Var.b.l();
        }
    }
}
