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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class fb2 extends LinearLayout {
    public final f6c a;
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
    public fb2(Activity activity, View view, int i, f6c f6cVar) {
        super(activity);
        int i2;
        int i3;
        ArrayList arrayList = new ArrayList();
        this.c = arrayList;
        this.d = new ArrayList();
        this.a = f6cVar;
        setBackground(j6c.e0(cm.M(18.0f), this, view, f6cVar));
        setPadding(cm.M(16.0f), cm.M(12.0f), cm.M(16.0f), cm.M(12.0f));
        setOrientation(1);
        if (i == 0) {
            TextView textView = new TextView(activity);
            this.b = textView;
            textView.setTextSize(1, 15.0f);
            m7c.X(textView, j6c.Tc, f6cVar);
            textView.setGravity(1);
            textView.setMaxWidth(cm.M(210.0f));
            arrayList.add(textView);
            addView(textView, zdf.r(-2, -2, 49));
        } else if (i == 1) {
            TextView textView2 = new TextView(activity);
            this.b = textView2;
            textView2.setTextSize(1, 15.0f);
            m7c.X(textView2, j6c.Tc, f6cVar);
            textView2.setGravity(1);
            textView2.setMaxWidth(cm.M(210.0f));
            arrayList.add(textView2);
            addView(textView2, zdf.r(-2, -2, 49));
        } else {
            ei9 ei9Var = new ei9(activity);
            ei9Var.setAutoRepeat(true);
            ei9Var.f(R.raw.utyan_saved_messages, v18.E1, v18.E1, null);
            ei9Var.d();
            addView(ei9Var, zdf.t(-2, -2, 49, 0, 2, 0, 0));
        }
        TextView textView3 = new TextView(activity);
        if (i == 0) {
            i2 = 2131751094;
        } else {
            if (i != 1) {
                textView3.setText(on6.M0(2131752142, null));
                textView3.setTextSize(1, 16.0f);
                textView3.setTypeface(cm.o());
                textView3.setGravity(1);
                m7c.X(textView3, j6c.Tc, f6cVar);
                arrayList.add(textView3);
                float f = 260.0f;
                textView3.setMaxWidth(cm.M(260.0f));
                addView(textView3, zdf.t(-2, -2, (i == 2 ? on6.a0 ? 5 : 3 : 1) | 48, 0, 8, 0, i == 2 ? 0 : 8));
                i3 = 0;
                while (i3 < 4) {
                    LinearLayout m = nk4.m(activity, 0);
                    addView(m, zdf.t(-2, -2, on6.a0 ? 5 : 3, 0, 8, 0, 0));
                    ImageView imageView = new ImageView(activity);
                    float f2 = f;
                    int i4 = j6c.Tc;
                    m7c.s(imageView, i4, f6cVar, PorterDuff.Mode.MULTIPLY);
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
                    m7c.X(textView4, i4, f6cVar);
                    this.c.add(textView4);
                    textView4.setGravity((on6.a0 ? 5 : 3) | 16);
                    textView4.setMaxWidth(cm.M(f2));
                    if (i3 != 0) {
                        if (i3 != 1) {
                            if (i3 != 2) {
                                if (i3 == 3) {
                                    if (i == 0) {
                                        textView4.setText(on6.M0(2131751095, null));
                                    } else if (i == 2) {
                                        textView4.setText(on6.M0(2131752144, null));
                                    } else {
                                        textView4.setText(on6.M0(2131749130, null));
                                    }
                                }
                            } else if (i == 0) {
                                textView4.setText(on6.M0(2131751096, null));
                            } else if (i == 2) {
                                textView4.setText(on6.M0(2131752145, null));
                            } else {
                                textView4.setText(on6.M0(2131749131, null));
                            }
                        } else if (i == 0) {
                            textView4.setText(on6.M0(2131751097, null));
                        } else if (i == 2) {
                            textView4.setText(on6.M0(2131752146, null));
                        } else {
                            textView4.setText(on6.M0(2131749132, null));
                        }
                    } else if (i == 0) {
                        textView4.setText(on6.M0(2131751098, null));
                    } else if (i == 2) {
                        textView4.setText(on6.M0(2131752147, null));
                    } else {
                        textView4.setText(on6.M0(2131749133, null));
                    }
                    if (on6.a0) {
                        m.addView(textView4, zdf.o(-2, -2));
                        if (i == 0) {
                            m.addView(imageView, zdf.k(8.0f, 3.0f, 0.0f, 0.0f, -2, -2));
                        } else if (i == 2) {
                            m.addView(imageView, zdf.k(8.0f, 7.0f, 0.0f, 0.0f, -2, -2));
                        } else {
                            m.addView(imageView, zdf.k(8.0f, 3.0f, 0.0f, 0.0f, -2, -2));
                        }
                    } else {
                        if (i == 0) {
                            m.addView(imageView, zdf.k(0.0f, 4.0f, 8.0f, 0.0f, -2, -2));
                        } else if (i == 2) {
                            m.addView(imageView, zdf.k(0.0f, 8.0f, 8.0f, 0.0f, -2, -2));
                        } else {
                            m.addView(imageView, zdf.k(0.0f, 4.0f, 8.0f, 0.0f, -2, -2));
                        }
                        m.addView(textView4, zdf.o(-2, -2));
                    }
                    i3++;
                    f = f2;
                }
            }
            i2 = 2131749122;
        }
        nk4.u(15.0f, i2, 1, textView3, null);
        m7c.X(textView3, j6c.Tc, f6cVar);
        arrayList.add(textView3);
        float f3 = 260.0f;
        textView3.setMaxWidth(cm.M(260.0f));
        addView(textView3, zdf.t(-2, -2, (i == 2 ? on6.a0 ? 5 : 3 : 1) | 48, 0, 8, 0, i == 2 ? 0 : 8));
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
            ((ImageView) arrayList2.get(i2)).setColorFilter(new PorterDuffColorFilter(j6c.u0(j6c.Tc, this.a), PorterDuff.Mode.MULTIPLY));
            i2++;
        }
    }
}
