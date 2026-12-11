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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class ca2 extends LinearLayout {
    public final ewb a;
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
    public ca2(Activity activity, View view, int i, ewb ewbVar) {
        super(activity);
        int i2;
        int i3;
        ArrayList arrayList = new ArrayList();
        this.c = arrayList;
        this.d = new ArrayList();
        this.a = ewbVar;
        int M = am.M(18.0f);
        Paint e = ewbVar != null ? ewbVar.e("paintChatActionBackground") : null;
        e = e == null ? jwb.U0("paintChatActionBackground") : e;
        int i4 = jwb.a;
        setBackground(new y1a(this, view, M, e));
        setPadding(am.M(16.0f), am.M(12.0f), am.M(16.0f), am.M(12.0f));
        setOrientation(1);
        if (i == 0) {
            TextView textView = new TextView(activity);
            this.b = textView;
            textView.setTextSize(1, 15.0f);
            hxb.X(textView, jwb.Zc, ewbVar);
            textView.setGravity(1);
            textView.setMaxWidth(am.M(210.0f));
            arrayList.add(textView);
            addView(textView, b1f.r(-2, -2, 49));
        } else if (i == 1) {
            TextView textView2 = new TextView(activity);
            this.b = textView2;
            textView2.setTextSize(1, 15.0f);
            hxb.X(textView2, jwb.Zc, ewbVar);
            textView2.setGravity(1);
            textView2.setMaxWidth(am.M(210.0f));
            arrayList.add(textView2);
            addView(textView2, b1f.r(-2, -2, 49));
        } else {
            ca9 ca9Var = new ca9(activity);
            ca9Var.setAutoRepeat(true);
            ca9Var.f(R.raw.utyan_saved_messages, ru7.E1, ru7.E1, null);
            ca9Var.d();
            addView(ca9Var, b1f.t(-2, -2, 49, 0, 2, 0, 0));
        }
        TextView textView3 = new TextView(activity);
        if (i == 0) {
            i2 = 2131751094;
        } else {
            if (i != 1) {
                textView3.setText(jh6.M0(2131752142, null));
                textView3.setTextSize(1, 16.0f);
                textView3.setTypeface(am.o());
                textView3.setGravity(1);
                hxb.X(textView3, jwb.Zc, ewbVar);
                arrayList.add(textView3);
                float f = 260.0f;
                textView3.setMaxWidth(am.M(260.0f));
                addView(textView3, b1f.t(-2, -2, (i == 2 ? jh6.a0 ? 5 : 3 : 1) | 48, 0, 8, 0, i == 2 ? 0 : 8));
                i3 = 0;
                while (i3 < 4) {
                    LinearLayout l = ku2.l(activity, 0);
                    addView(l, b1f.t(-2, -2, jh6.a0 ? 5 : 3, 0, 8, 0, 0));
                    ImageView imageView = new ImageView(activity);
                    float f2 = f;
                    int i5 = jwb.Zc;
                    hxb.s(imageView, i5, ewbVar, PorterDuff.Mode.MULTIPLY);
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
                    hxb.X(textView4, i5, ewbVar);
                    this.c.add(textView4);
                    textView4.setGravity((jh6.a0 ? 5 : 3) | 16);
                    textView4.setMaxWidth(am.M(f2));
                    if (i3 != 0) {
                        if (i3 != 1) {
                            if (i3 != 2) {
                                if (i3 == 3) {
                                    if (i == 0) {
                                        textView4.setText(jh6.M0(2131751095, null));
                                    } else if (i == 2) {
                                        textView4.setText(jh6.M0(2131752144, null));
                                    } else {
                                        textView4.setText(jh6.M0(2131749175, null));
                                    }
                                }
                            } else if (i == 0) {
                                textView4.setText(jh6.M0(2131751096, null));
                            } else if (i == 2) {
                                textView4.setText(jh6.M0(2131752145, null));
                            } else {
                                textView4.setText(jh6.M0(2131749176, null));
                            }
                        } else if (i == 0) {
                            textView4.setText(jh6.M0(2131751097, null));
                        } else if (i == 2) {
                            textView4.setText(jh6.M0(2131752146, null));
                        } else {
                            textView4.setText(jh6.M0(2131749177, null));
                        }
                    } else if (i == 0) {
                        textView4.setText(jh6.M0(2131751098, null));
                    } else if (i == 2) {
                        textView4.setText(jh6.M0(2131752147, null));
                    } else {
                        textView4.setText(jh6.M0(2131749178, null));
                    }
                    if (jh6.a0) {
                        l.addView(textView4, b1f.o(-2, -2));
                        if (i == 0) {
                            l.addView(imageView, b1f.k(8.0f, 3.0f, 0.0f, 0.0f, -2, -2));
                        } else if (i == 2) {
                            l.addView(imageView, b1f.k(8.0f, 7.0f, 0.0f, 0.0f, -2, -2));
                        } else {
                            l.addView(imageView, b1f.k(8.0f, 3.0f, 0.0f, 0.0f, -2, -2));
                        }
                    } else {
                        if (i == 0) {
                            l.addView(imageView, b1f.k(0.0f, 4.0f, 8.0f, 0.0f, -2, -2));
                        } else if (i == 2) {
                            l.addView(imageView, b1f.k(0.0f, 8.0f, 8.0f, 0.0f, -2, -2));
                        } else {
                            l.addView(imageView, b1f.k(0.0f, 4.0f, 8.0f, 0.0f, -2, -2));
                        }
                        l.addView(textView4, b1f.o(-2, -2));
                    }
                    i3++;
                    f = f2;
                }
            }
            i2 = 2131749167;
        }
        ah4.u(15.0f, i2, 1, textView3, null);
        hxb.X(textView3, jwb.Zc, ewbVar);
        arrayList.add(textView3);
        float f3 = 260.0f;
        textView3.setMaxWidth(am.M(260.0f));
        addView(textView3, b1f.t(-2, -2, (i == 2 ? jh6.a0 ? 5 : 3 : 1) | 48, 0, 8, 0, i == 2 ? 0 : 8));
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
            ((ImageView) arrayList2.get(i2)).setColorFilter(new PorterDuffColorFilter(jwb.w0(jwb.Zc, this.a), PorterDuff.Mode.MULTIPLY));
            i2++;
        }
    }
}
