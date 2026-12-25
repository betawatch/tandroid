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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class bo4 extends oa {
    public final Context d;
    public final /* synthetic */ eo4 e;

    public bo4(eo4 eo4Var, Context context) {
        this.e = eo4Var;
        this.d = context;
    }

    @Override // tn9
    public final boolean D(vo9 vo9Var) {
        int i = vo9Var.f;
        return (i == 3 || i == 0 || i == 2 || i == 5 || i == 9 || i == 11) ? false : true;
    }

    @Override // zn9
    public final int b() {
        return this.e.T.size();
    }

    @Override // zn9
    public final int d(int i) {
        wn4 wn4Var = (wn4) this.e.T.get(i);
        if (wn4Var == null) {
            return 3;
        }
        return wn4Var.a;
    }

    @Override // zn9
    public final void t(vo9 vo9Var, int i) {
        String M0;
        int i2;
        eo4 eo4Var = this.e;
        ArrayList arrayList = eo4Var.T;
        wn4 wn4Var = (wn4) arrayList.get(i);
        if (wn4Var != null) {
            int i3 = i + 1;
            boolean z = false;
            boolean z2 = (i3 >= arrayList.size() || (i2 = ((wn4) arrayList.get(i3)).a) == 3 || i2 == 6) ? false : true;
            int i4 = vo9Var.f;
            View view = vo9Var.a;
            if (i4 == 0) {
                tr5 tr5Var = (tr5) view;
                boolean z3 = wn4Var.f;
                String str = wn4Var.d;
                if (z3) {
                    tr5Var.setText(eo4.M0(0, str, false));
                    return;
                } else {
                    tr5Var.setText(str);
                    return;
                }
            }
            if (i4 == 1) {
                vuc vucVar = (vuc) view;
                String str2 = wn4Var.i;
                if (str2 != null) {
                    vucVar.d(str2, wn4Var.d, null, z2);
                    return;
                }
                long j = wn4Var.h;
                if (j > 0) {
                    TLRPC.User b2 = eo4Var.getMessagesController().b2(Long.valueOf(j));
                    if (b2 != null) {
                        vucVar.d(b2, null, b2.bot ? uo6.M0(2131753111, null) : b2.contact ? uo6.M0(2131750715, null) : uo6.M0(2131750642, null), z2);
                        return;
                    }
                    return;
                }
                TLRPC.Chat O0 = eo4Var.getMessagesController().O0(Long.valueOf(-j));
                if (O0 != null) {
                    if (fh2.Y(O0)) {
                        M0 = uo6.M0(2131751913, null);
                    } else if (O0.participants_count != 0) {
                        boolean V = fh2.V(O0);
                        int i5 = O0.participants_count;
                        M0 = V ? uo6.H(',', "Subscribers", i5) : uo6.H(',', "Members", i5);
                    } else {
                        M0 = !fh2.t0(O0) ? (!fh2.T(O0) || O0.megagroup) ? uo6.M0(2131748280, null) : uo6.M0(2131752258, null) : (!fh2.T(O0) || O0.megagroup) ? uo6.M0(2131748277, null) : uo6.M0(2131752247, null);
                    }
                    vucVar.d(O0, null, M0, z2);
                    return;
                }
                return;
            }
            if (i4 != 4) {
                switch (i4) {
                    case 6:
                        ((m4c) view).setText(wn4Var.d);
                        break;
                    case 7:
                        ((yn4) view).e(wn4Var.m, z2);
                        break;
                    case 8:
                        nn4 nn4Var = (nn4) view;
                        if (nn4Var.c != z2) {
                            nn4Var.c = z2;
                            nn4Var.setWillNotDraw(!z2);
                            break;
                        }
                        break;
                    case 9:
                        un4 un4Var = (un4) view;
                        eo4Var.M = un4Var;
                        un4Var.e(co.cloneSpans(eo4Var.x, -1, un4Var.s.getPaint().getFontMetricsInt(), 0.5f), false);
                        eo4Var.M.d(eo4Var.getUserConfig().p() ? eo4Var.I : -1, false);
                        eo4Var.M.setText(uo6.M0(2131750540, null));
                        break;
                    case 10:
                        yj8 yj8Var = (yj8) view;
                        yj8Var.setCloseAsLock(!eo4Var.getUserConfig().p());
                        yj8Var.a(eo4Var.getUserConfig().p() ? eo4Var.I : -1, false);
                        yj8Var.setOnColorClick(new uw1(this, yj8Var, (byte) 24));
                        break;
                    case 11:
                        vn4 vn4Var = (vn4) view;
                        eo4Var.N = vn4Var;
                        vn4Var.setText(wn4Var.d);
                        nk nkVar = vn4Var.r;
                        nkVar.setText(wn4Var.e);
                        nkVar.setOnClickListener(wn4Var.c);
                        break;
                }
                return;
            }
            ln4 ln4Var = (ln4) view;
            boolean z4 = wn4Var.l;
            ImageView imageView = ln4Var.a;
            TextView textView = ln4Var.b;
            f8c.s(imageView, z4 ? d7c.k7 : d7c.i6, null, PorterDuff.Mode.MULTIPLY);
            f8c.X(textView, z4 ? d7c.j7 : d7c.k6, null);
            int i6 = wn4Var.k;
            String str3 = wn4Var.d;
            ImageView imageView2 = ln4Var.a;
            int i7 = uo6.a0 ? -1 : 1;
            if (i6 == 0) {
                imageView2.setVisibility(8);
            } else {
                imageView2.setVisibility(0);
                imageView2.setImageResource(i6);
            }
            if (uo6.a0) {
                ((ViewGroup.MarginLayoutParams) textView.getLayoutParams()).rightMargin = cn.M(i6 == 0 ? 24.0f : 72.0f);
            } else {
                ((ViewGroup.MarginLayoutParams) textView.getLayoutParams()).leftMargin = cn.M(i6 == 0 ? 24.0f : 72.0f);
            }
            textView.setText(str3);
            if (!z2 && i6 != 0) {
                z = true;
            }
            Boolean bool = ln4Var.e;
            if (bool == null || bool.booleanValue() != z) {
                ln4Var.e = Boolean.valueOf(z);
                if (ln4Var.c == i6) {
                    textView.clearAnimation();
                    textView.animate().translationX(z ? cn.M(i7 * (-7)) : 0.0f).setDuration(180L).setInterpolator(k93.h).start();
                } else {
                    textView.setTranslationX(z ? cn.M(i7 * (-7)) : 0.0f);
                }
            }
            ln4Var.d = z2;
            ln4Var.setWillNotDraw(!z2);
            ln4Var.c = i6;
        }
    }

    @Override // zn9
    public final vo9 x(ViewGroup viewGroup, int i) {
        z6c z6cVar;
        int i2;
        View view;
        int i3;
        View view2;
        int i4;
        int i5;
        z6c z6cVar2;
        z6c z6cVar3;
        Context context = this.d;
        eo4 eo4Var = this.e;
        switch (i) {
            case 0:
                view2 = new tr5(context, 22);
                view = view2;
                break;
            case 1:
                vuc vucVar = new vuc(context, 6, 0, false);
                vucVar.setSelfAsSavedMessages(true);
                view = vucVar;
                break;
            case 2:
                j5b j5bVar = (j5b) eo4Var.fragmentView;
                String M0 = uo6.M0(2131750655, null);
                z6cVar = ((e) eo4Var).resourceProvider;
                zn4 zn4Var = new zn4(this.d, j5bVar, M0, false, 12, z6cVar);
                eo4Var.O = zn4Var;
                zn4Var.r = false;
                zn4Var.s = true;
                f04 f04Var = zn4Var.b;
                f04Var.getEditText().setEmojiColor(Integer.valueOf(eo4Var.getThemedColor(d7c.xi)));
                f04Var.setEmojiViewCacheType(25);
                f04Var.setText(eo4Var.x);
                i2 = ((e) eo4Var).currentAccount;
                rn.r(i2, eo4Var.y);
                r04 editText = f04Var.getEditText();
                editText.addTextChangedListener(new bk());
                editText.addTextChangedListener(new d7(this, (byte) 23));
                editText.setPadding(cn.M(7.0f), editText.getPaddingTop(), editText.getPaddingRight(), editText.getPaddingBottom());
                f04Var.getEditText().setImeOptions(268435462);
                view = zn4Var;
                break;
            case 3:
                view = new qua(context, (hd9) null);
                break;
            case 4:
                ln4 ln4Var = new ln4(context);
                ln4Var.d = true;
                ln4Var.e = null;
                ImageView imageView = new ImageView(context);
                ln4Var.a = imageView;
                imageView.setScaleType(ImageView.ScaleType.CENTER);
                ln4Var.addView(imageView, eff.d(24, 24.0f, (uo6.a0 ? 5 : 3) | 16, 24.0f, 0.0f, 24.0f, 0.0f));
                TextView textView = new TextView(context);
                ln4Var.b = textView;
                textView.setTextSize(1, 16.0f);
                textView.setLines(1);
                textView.setSingleLine();
                int i6 = 24;
                if (uo6.a0) {
                    i3 = 24;
                    i6 = 0;
                } else {
                    i3 = 0;
                }
                textView.setPadding(i3, 0, i6, 0);
                textView.setGravity(uo6.a0 ? 5 : 3);
                boolean z = uo6.a0;
                ln4Var.addView(textView, eff.d(-1, -2.0f, 23, z ? 0.0f : 72.0f, 0.0f, z ? 72.0f : 0.0f, 0.0f));
                view = ln4Var;
                break;
            case 5:
                me meVar = new me(context, (byte) 22);
                yi9 yi9Var = new yi9(context);
                meVar.b = yi9Var;
                yi9Var.f(R.raw.filter_new, 100, 100, null);
                yi9Var.setScaleType(ImageView.ScaleType.CENTER);
                yi9Var.d();
                meVar.addView(yi9Var, eff.d(100, 100.0f, 17, 0.0f, 0.0f, 0.0f, 0.0f));
                yi9Var.setOnClickListener(new vk3(meVar, (byte) 15));
                view2 = meVar;
                view = view2;
                break;
            case 6:
            default:
                view = new m4c(context);
                break;
            case 7:
                i4 = ((e) eo4Var).currentAccount;
                view = new ao4(this, this.d, eo4Var, i4, eo4Var.r.a);
                break;
            case 8:
                view = new nn4(context);
                break;
            case 9:
                view = new un4(eo4Var, context);
                break;
            case 10:
                Activity parentActivity = eo4Var.getParentActivity();
                i5 = ((e) eo4Var).currentAccount;
                z6cVar2 = ((e) eo4Var).resourceProvider;
                view = new yj8(2, i5, z6cVar2, parentActivity);
                break;
            case 11:
                z6cVar3 = ((e) eo4Var).resourceProvider;
                view = new vn4(context, z6cVar3);
                break;
        }
        return new en9(view);
    }

    @Override // zn9
    public final void y(vo9 vo9Var) {
        int i = vo9Var.f;
        if (i == 2 || i != 9) {
            return;
        }
        un4 un4Var = (un4) vo9Var.a;
        eo4 eo4Var = this.e;
        un4Var.e(co.cloneSpans(eo4Var.x, -1, eo4Var.M.s.getPaint().getFontMetricsInt(), 0.5f), true);
    }

    @Override // zn9
    public final void z(vo9 vo9Var) {
        if (vo9Var.f == 2) {
            i04 i04Var = (i04) vo9Var.a;
            i04Var.b.m(true);
            i04Var.b.l();
        }
    }
}
