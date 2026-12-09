// default package

import android.app.Activity;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class ea2 extends LinearLayout {
    public final iwb a;
    public final TextView b;
    public final ArrayList c;
    public final ArrayList d;

    /* JADX WARN: Removed duplicated region for block: B:15:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x011a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ea2(Activity activity, View view, int i, iwb iwbVar) {
        super(activity);
        int i2;
        int i3;
        ArrayList arrayList = new ArrayList();
        this.c = arrayList;
        this.d = new ArrayList();
        this.a = iwbVar;
        int M = bm.M(18.0f);
        Paint e = iwbVar != null ? iwbVar.e("paintChatActionBackground") : null;
        e = e == null ? nwb.U0("paintChatActionBackground") : e;
        int i4 = nwb.a;
        setBackground(new h2a(this, view, M, e));
        setPadding(bm.M(16.0f), bm.M(12.0f), bm.M(16.0f), bm.M(12.0f));
        setOrientation(1);
        if (i == 0) {
            TextView textView = new TextView(activity);
            this.b = textView;
            textView.setTextSize(1, 15.0f);
            lxb.X(textView, nwb.Zc, iwbVar);
            textView.setGravity(1);
            textView.setMaxWidth(bm.M(210.0f));
            arrayList.add(textView);
            addView(textView, k1f.r(-2, -2, 49));
        } else if (i == 1) {
            TextView textView2 = new TextView(activity);
            this.b = textView2;
            textView2.setTextSize(1, 15.0f);
            lxb.X(textView2, nwb.Zc, iwbVar);
            textView2.setGravity(1);
            textView2.setMaxWidth(bm.M(210.0f));
            arrayList.add(textView2);
            addView(textView2, k1f.r(-2, -2, 49));
        } else {
            la9 la9Var = new la9(activity);
            la9Var.setAutoRepeat(true);
            la9Var.f(R.raw.utyan_saved_messages, dv7.E1, dv7.E1, null);
            la9Var.d();
            addView(la9Var, k1f.t(-2, -2, 49, 0, 2, 0, 0));
        }
        TextView textView3 = new TextView(activity);
        if (i == 0) {
            i2 = 2131751093;
        } else {
            if (i != 1) {
                textView3.setText(kh6.M0(2131752141, null));
                textView3.setTextSize(1, 16.0f);
                textView3.setTypeface(bm.o());
                textView3.setGravity(1);
                lxb.X(textView3, nwb.Zc, iwbVar);
                arrayList.add(textView3);
                float f = 260.0f;
                textView3.setMaxWidth(bm.M(260.0f));
                addView(textView3, k1f.t(-2, -2, (i == 2 ? kh6.a0 ? 5 : 3 : 1) | 48, 0, 8, 0, i == 2 ? 0 : 8));
                i3 = 0;
                while (i3 < 4) {
                    LinearLayout l = lu2.l(activity, 0);
                    addView(l, k1f.t(-2, -2, kh6.a0 ? 5 : 3, 0, 8, 0, 0));
                    ImageView imageView = new ImageView(activity);
                    float f2 = f;
                    int i5 = nwb.Zc;
                    lxb.s(imageView, i5, iwbVar, PorterDuff.Mode.MULTIPLY);
                    if (i == 0) {
                        imageView.setImageResource(R.drawable.ic_lock_white);
                    } else if (i == 2) {
                        imageView.setImageResource(R.drawable.list_circle);
                    } else {
                        imageView.setImageResource(R.drawable.groups_overview_check);
                    }
                    this.d.add(imageView);
                    TextView textView4 = new TextView(activity);
                    textView4.setTextSize(1, 15.0f);
                    lxb.X(textView4, i5, iwbVar);
                    this.c.add(textView4);
                    textView4.setGravity((kh6.a0 ? 5 : 3) | 16);
                    textView4.setMaxWidth(bm.M(f2));
                    if (i3 != 0) {
                        if (i3 != 1) {
                            if (i3 != 2) {
                                if (i3 == 3) {
                                    if (i == 0) {
                                        textView4.setText(kh6.M0(2131751094, null));
                                    } else if (i == 2) {
                                        textView4.setText(kh6.M0(2131752143, null));
                                    } else {
                                        textView4.setText(kh6.M0(2131749183, null));
                                    }
                                }
                            } else if (i == 0) {
                                textView4.setText(kh6.M0(2131751095, null));
                            } else if (i == 2) {
                                textView4.setText(kh6.M0(2131752144, null));
                            } else {
                                textView4.setText(kh6.M0(2131749184, null));
                            }
                        } else if (i == 0) {
                            textView4.setText(kh6.M0(2131751096, null));
                        } else if (i == 2) {
                            textView4.setText(kh6.M0(2131752145, null));
                        } else {
                            textView4.setText(kh6.M0(2131749185, null));
                        }
                    } else if (i == 0) {
                        textView4.setText(kh6.M0(2131751097, null));
                    } else if (i == 2) {
                        textView4.setText(kh6.M0(2131752146, null));
                    } else {
                        textView4.setText(kh6.M0(2131749186, null));
                    }
                    if (kh6.a0) {
                        l.addView(textView4, k1f.o(-2, -2));
                        if (i == 0) {
                            l.addView(imageView, k1f.k(8.0f, 3.0f, 0.0f, 0.0f, -2, -2));
                        } else if (i == 2) {
                            l.addView(imageView, k1f.k(8.0f, 7.0f, 0.0f, 0.0f, -2, -2));
                        } else {
                            l.addView(imageView, k1f.k(8.0f, 3.0f, 0.0f, 0.0f, -2, -2));
                        }
                    } else {
                        if (i == 0) {
                            l.addView(imageView, k1f.k(0.0f, 4.0f, 8.0f, 0.0f, -2, -2));
                        } else if (i == 2) {
                            l.addView(imageView, k1f.k(0.0f, 8.0f, 8.0f, 0.0f, -2, -2));
                        } else {
                            l.addView(imageView, k1f.k(0.0f, 4.0f, 8.0f, 0.0f, -2, -2));
                        }
                        l.addView(textView4, k1f.o(-2, -2));
                    }
                    i3++;
                    f = f2;
                }
            }
            i2 = 2131749175;
        }
        bh4.u(15.0f, i2, 1, textView3, null);
        lxb.X(textView3, nwb.Zc, iwbVar);
        arrayList.add(textView3);
        float f3 = 260.0f;
        textView3.setMaxWidth(bm.M(260.0f));
        addView(textView3, k1f.t(-2, -2, (i == 2 ? kh6.a0 ? 5 : 3 : 1) | 48, 0, 8, 0, i == 2 ? 0 : 8));
        i3 = 0;
        while (i3 < 4) {
        }
    }

    public void setStatusText(CharSequence charSequence) {
        this.b.setText(charSequence);
    }

    public void setTextColor(int i) {
        int i2 = 0;
        int i3 = 0;
        while (true) {
            ArrayList arrayList = this.c;
            if (i3 >= arrayList.size()) {
                break;
            }
            ((TextView) arrayList.get(i3)).setTextColor(i);
            i3++;
        }
        while (true) {
            ArrayList arrayList2 = this.d;
            if (i2 >= arrayList2.size()) {
                return;
            }
            ((ImageView) arrayList2.get(i2)).setColorFilter(new PorterDuffColorFilter(nwb.w0(nwb.Zc, this.a), PorterDuff.Mode.MULTIPLY));
            i2++;
        }
    }
}
