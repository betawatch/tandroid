// default package

import android.app.Activity;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class gc2 extends LinearLayout {
    public final h8c a;
    public final TextView b;
    public final ArrayList c;
    public final ArrayList d;

    /* JADX WARN: Removed duplicated region for block: B:10:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0107  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public gc2(Activity activity, View view, int i, h8c h8cVar) {
        super(activity);
        int i2;
        int i3;
        ArrayList arrayList = new ArrayList();
        this.c = arrayList;
        this.d = new ArrayList();
        this.a = h8cVar;
        setBackground(l8c.f0(cn.M(18.0f), this, view, h8cVar));
        setPadding(cn.M(16.0f), cn.M(12.0f), cn.M(16.0f), cn.M(12.0f));
        setOrientation(1);
        if (i == 0) {
            TextView textView = new TextView(activity);
            this.b = textView;
            textView.setTextSize(1, 15.0f);
            n9c.X(textView, l8c.Tc, h8cVar);
            textView.setGravity(1);
            textView.setMaxWidth(cn.M(210.0f));
            arrayList.add(textView);
            addView(textView, mgf.r(-2, -2, 49));
        } else if (i == 1) {
            TextView textView2 = new TextView(activity);
            this.b = textView2;
            textView2.setTextSize(1, 15.0f);
            n9c.X(textView2, l8c.Tc, h8cVar);
            textView2.setGravity(1);
            textView2.setMaxWidth(cn.M(210.0f));
            arrayList.add(textView2);
            addView(textView2, mgf.r(-2, -2, 49));
        } else {
            yj9 yj9Var = new yj9(activity);
            yj9Var.setAutoRepeat(true);
            yj9Var.f(R.raw.utyan_saved_messages, j38.E1, j38.E1, null);
            yj9Var.d();
            addView(yj9Var, mgf.t(-2, -2, 49, 0, 2, 0, 0));
        }
        TextView textView3 = new TextView(activity);
        if (i == 0) {
            i2 = 2131751058;
        } else {
            if (i != 1) {
                textView3.setText(xo6.M0(2131752106, null));
                textView3.setTextSize(1, 16.0f);
                textView3.setTypeface(cn.o());
                textView3.setGravity(1);
                n9c.X(textView3, l8c.Tc, h8cVar);
                arrayList.add(textView3);
                float f = 260.0f;
                textView3.setMaxWidth(cn.M(260.0f));
                addView(textView3, mgf.t(-2, -2, (i == 2 ? xo6.a0 ? 5 : 3 : 1) | 48, 0, 8, 0, i == 2 ? 0 : 8));
                i3 = 0;
                while (i3 < 4) {
                    LinearLayout m = rl4.m(activity, 0);
                    addView(m, mgf.t(-2, -2, xo6.a0 ? 5 : 3, 0, 8, 0, 0));
                    ImageView imageView = new ImageView(activity);
                    float f2 = f;
                    int i4 = l8c.Tc;
                    n9c.s(imageView, i4, h8cVar, PorterDuff.Mode.MULTIPLY);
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
                    n9c.X(textView4, i4, h8cVar);
                    this.c.add(textView4);
                    textView4.setGravity((xo6.a0 ? 5 : 3) | 16);
                    textView4.setMaxWidth(cn.M(f2));
                    if (i3 != 0) {
                        if (i3 != 1) {
                            if (i3 != 2) {
                                if (i3 == 3) {
                                    if (i == 0) {
                                        textView4.setText(xo6.M0(2131751059, null));
                                    } else if (i == 2) {
                                        textView4.setText(xo6.M0(2131752108, null));
                                    } else {
                                        textView4.setText(xo6.M0(2131749084, null));
                                    }
                                }
                            } else if (i == 0) {
                                textView4.setText(xo6.M0(2131751060, null));
                            } else if (i == 2) {
                                textView4.setText(xo6.M0(2131752109, null));
                            } else {
                                textView4.setText(xo6.M0(2131749085, null));
                            }
                        } else if (i == 0) {
                            textView4.setText(xo6.M0(2131751061, null));
                        } else if (i == 2) {
                            textView4.setText(xo6.M0(2131752110, null));
                        } else {
                            textView4.setText(xo6.M0(2131749086, null));
                        }
                    } else if (i == 0) {
                        textView4.setText(xo6.M0(2131751062, null));
                    } else if (i == 2) {
                        textView4.setText(xo6.M0(2131752111, null));
                    } else {
                        textView4.setText(xo6.M0(2131749087, null));
                    }
                    if (xo6.a0) {
                        m.addView(textView4, mgf.o(-2, -2));
                        if (i == 0) {
                            m.addView(imageView, mgf.k(8.0f, 3.0f, 0.0f, 0.0f, -2, -2));
                        } else if (i == 2) {
                            m.addView(imageView, mgf.k(8.0f, 7.0f, 0.0f, 0.0f, -2, -2));
                        } else {
                            m.addView(imageView, mgf.k(8.0f, 3.0f, 0.0f, 0.0f, -2, -2));
                        }
                    } else {
                        if (i == 0) {
                            m.addView(imageView, mgf.k(0.0f, 4.0f, 8.0f, 0.0f, -2, -2));
                        } else if (i == 2) {
                            m.addView(imageView, mgf.k(0.0f, 8.0f, 8.0f, 0.0f, -2, -2));
                        } else {
                            m.addView(imageView, mgf.k(0.0f, 4.0f, 8.0f, 0.0f, -2, -2));
                        }
                        m.addView(textView4, mgf.o(-2, -2));
                    }
                    i3++;
                    f = f2;
                }
            }
            i2 = 2131749076;
        }
        rl4.u(15.0f, i2, 1, textView3, null);
        n9c.X(textView3, l8c.Tc, h8cVar);
        arrayList.add(textView3);
        float f3 = 260.0f;
        textView3.setMaxWidth(cn.M(260.0f));
        addView(textView3, mgf.t(-2, -2, (i == 2 ? xo6.a0 ? 5 : 3 : 1) | 48, 0, 8, 0, i == 2 ? 0 : 8));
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
            ((ImageView) arrayList2.get(i2)).setColorFilter(new PorterDuffColorFilter(l8c.u0(l8c.Tc, this.a), PorterDuff.Mode.MULTIPLY));
            i2++;
        }
    }
}
