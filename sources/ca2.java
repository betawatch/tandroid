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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class ca2 extends LinearLayout {
    public final ayb a;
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
    public ca2(Activity activity, View view, int i, ayb aybVar) {
        super(activity);
        int i2;
        int i3;
        ArrayList arrayList = new ArrayList();
        this.c = arrayList;
        this.d = new ArrayList();
        this.a = aybVar;
        setBackground(eyb.e0(bm.M(18.0f), this, view, aybVar));
        setPadding(bm.M(16.0f), bm.M(12.0f), bm.M(16.0f), bm.M(12.0f));
        setOrientation(1);
        if (i == 0) {
            TextView textView = new TextView(activity);
            this.b = textView;
            textView.setTextSize(1, 15.0f);
            gzb.X(textView, eyb.Tc, aybVar);
            textView.setGravity(1);
            textView.setMaxWidth(bm.M(210.0f));
            arrayList.add(textView);
            addView(textView, j3f.r(-2, -2, 49));
        } else if (i == 1) {
            TextView textView2 = new TextView(activity);
            this.b = textView2;
            textView2.setTextSize(1, 15.0f);
            gzb.X(textView2, eyb.Tc, aybVar);
            textView2.setGravity(1);
            textView2.setMaxWidth(bm.M(210.0f));
            arrayList.add(textView2);
            addView(textView2, j3f.r(-2, -2, 49));
        } else {
            hb9 hb9Var = new hb9(activity);
            hb9Var.setAutoRepeat(true);
            hb9Var.f(R.raw.utyan_saved_messages, sv7.E1, sv7.E1, null);
            hb9Var.d();
            addView(hb9Var, j3f.t(-2, -2, 49, 0, 2, 0, 0));
        }
        TextView textView3 = new TextView(activity);
        if (i == 0) {
            i2 = 2131751094;
        } else {
            if (i != 1) {
                textView3.setText(ii6.M0(2131752142, null));
                textView3.setTextSize(1, 16.0f);
                textView3.setTypeface(bm.o());
                textView3.setGravity(1);
                gzb.X(textView3, eyb.Tc, aybVar);
                arrayList.add(textView3);
                float f = 260.0f;
                textView3.setMaxWidth(bm.M(260.0f));
                addView(textView3, j3f.t(-2, -2, (i == 2 ? ii6.a0 ? 5 : 3 : 1) | 48, 0, 8, 0, i == 2 ? 0 : 8));
                i3 = 0;
                while (i3 < 4) {
                    LinearLayout k = zu2.k(activity, 0);
                    addView(k, j3f.t(-2, -2, ii6.a0 ? 5 : 3, 0, 8, 0, 0));
                    ImageView imageView = new ImageView(activity);
                    float f2 = f;
                    int i4 = eyb.Tc;
                    gzb.s(imageView, i4, aybVar, PorterDuff.Mode.MULTIPLY);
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
                    gzb.X(textView4, i4, aybVar);
                    this.c.add(textView4);
                    textView4.setGravity((ii6.a0 ? 5 : 3) | 16);
                    textView4.setMaxWidth(bm.M(f2));
                    if (i3 != 0) {
                        if (i3 != 1) {
                            if (i3 != 2) {
                                if (i3 == 3) {
                                    if (i == 0) {
                                        textView4.setText(ii6.M0(2131751095, null));
                                    } else if (i == 2) {
                                        textView4.setText(ii6.M0(2131752144, null));
                                    } else {
                                        textView4.setText(ii6.M0(2131749166, null));
                                    }
                                }
                            } else if (i == 0) {
                                textView4.setText(ii6.M0(2131751096, null));
                            } else if (i == 2) {
                                textView4.setText(ii6.M0(2131752145, null));
                            } else {
                                textView4.setText(ii6.M0(2131749167, null));
                            }
                        } else if (i == 0) {
                            textView4.setText(ii6.M0(2131751097, null));
                        } else if (i == 2) {
                            textView4.setText(ii6.M0(2131752146, null));
                        } else {
                            textView4.setText(ii6.M0(2131749168, null));
                        }
                    } else if (i == 0) {
                        textView4.setText(ii6.M0(2131751098, null));
                    } else if (i == 2) {
                        textView4.setText(ii6.M0(2131752147, null));
                    } else {
                        textView4.setText(ii6.M0(2131749169, null));
                    }
                    if (ii6.a0) {
                        k.addView(textView4, j3f.o(-2, -2));
                        if (i == 0) {
                            k.addView(imageView, j3f.k(8.0f, 3.0f, 0.0f, 0.0f, -2, -2));
                        } else if (i == 2) {
                            k.addView(imageView, j3f.k(8.0f, 7.0f, 0.0f, 0.0f, -2, -2));
                        } else {
                            k.addView(imageView, j3f.k(8.0f, 3.0f, 0.0f, 0.0f, -2, -2));
                        }
                    } else {
                        if (i == 0) {
                            k.addView(imageView, j3f.k(0.0f, 4.0f, 8.0f, 0.0f, -2, -2));
                        } else if (i == 2) {
                            k.addView(imageView, j3f.k(0.0f, 8.0f, 8.0f, 0.0f, -2, -2));
                        } else {
                            k.addView(imageView, j3f.k(0.0f, 4.0f, 8.0f, 0.0f, -2, -2));
                        }
                        k.addView(textView4, j3f.o(-2, -2));
                    }
                    i3++;
                    f = f2;
                }
            }
            i2 = 2131749158;
        }
        jo4.u(15.0f, i2, 1, textView3, null);
        gzb.X(textView3, eyb.Tc, aybVar);
        arrayList.add(textView3);
        float f3 = 260.0f;
        textView3.setMaxWidth(bm.M(260.0f));
        addView(textView3, j3f.t(-2, -2, (i == 2 ? ii6.a0 ? 5 : 3 : 1) | 48, 0, 8, 0, i == 2 ? 0 : 8));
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
            ((ImageView) arrayList2.get(i2)).setColorFilter(new PorterDuffColorFilter(eyb.u0(eyb.Tc, this.a), PorterDuff.Mode.MULTIPLY));
            i2++;
        }
    }
}
