// default package

import android.content.Context;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.hardware.SensorManager;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.method.LinkMovementMethod;
import android.view.ContextThemeWrapper;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class o67 extends eq {
    public TextView H;
    public LinearLayout I;
    public Button J;
    public ProgressBar K;
    public ListView L;
    public m67 M;
    public final vk N;
    public boolean O;
    public long P;
    public final c1 Q;
    public final j87 f;
    public final l67 h;
    public b87 n;
    public ArrayList r;
    public TextView s;
    public TextView w;
    public RelativeLayout x;
    public TextView y;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public o67(Context context) {
        super(r3, r1 == 0 ? nff.e(r3) : r1);
        byte b = 0;
        ContextThemeWrapper a = nff.a(context, false);
        int g = nff.g(a, R.attr.mediaRouteTheme);
        this.n = b87.c;
        this.Q = new c1(this, (byte) 7);
        this.f = j87.d(getContext());
        this.h = new l67(this, b);
        this.N = new vk(this, (byte) 8);
    }

    @Override // eq, android.app.Dialog, android.content.DialogInterface
    public final void dismiss() {
        try {
            getContext().unregisterReceiver(this.N);
        } catch (IllegalArgumentException unused) {
        }
        super.dismiss();
    }

    public final void e(List list) {
        this.P = SystemClock.uptimeMillis();
        this.r.clear();
        this.r.addAll(list);
        this.M.notifyDataSetChanged();
        c1 c1Var = this.Q;
        c1Var.removeMessages(3);
        c1Var.removeMessages(2);
        if (!list.isEmpty()) {
            i(1);
        } else {
            i(0);
            c1Var.sendMessageDelayed(c1Var.obtainMessage(2), 5000L);
        }
    }

    public final void f() {
        if (this.O) {
            this.f.getClass();
            j87.b();
            ArrayList arrayList = new ArrayList(j87.c().j);
            int size = arrayList.size();
            while (true) {
                int i = size - 1;
                if (size <= 0) {
                    break;
                }
                h87 h87Var = (h87) arrayList.get(i);
                if (h87Var.d() || !h87Var.g || !h87Var.h(this.n)) {
                    arrayList.remove(i);
                }
                size = i;
            }
            Collections.sort(arrayList, n67.b);
            if (SystemClock.uptimeMillis() - this.P >= 300) {
                e(arrayList);
                return;
            }
            c1 c1Var = this.Q;
            c1Var.removeMessages(1);
            c1Var.sendMessageAtTime(c1Var.obtainMessage(1, arrayList), this.P + 300);
        }
    }

    public final void h(b87 b87Var) {
        if (b87Var == null) {
            nn6.k("selector must not be null");
            return;
        }
        if (this.n.equals(b87Var)) {
            return;
        }
        this.n = b87Var;
        if (this.O) {
            j87 j87Var = this.f;
            l67 l67Var = this.h;
            j87Var.h(l67Var);
            j87Var.a(b87Var, l67Var, 1);
        }
        f();
    }

    public final void i(int i) {
        if (i == 0) {
            setTitle(R.string.mr_chooser_title);
            this.L.setVisibility(8);
            this.w.setVisibility(0);
            this.K.setVisibility(0);
            this.I.setVisibility(8);
            this.J.setVisibility(8);
            this.H.setVisibility(8);
            this.x.setVisibility(8);
            return;
        }
        if (i == 1) {
            setTitle(R.string.mr_chooser_title);
            this.L.setVisibility(0);
            this.w.setVisibility(8);
            this.K.setVisibility(8);
            this.I.setVisibility(8);
            this.J.setVisibility(8);
            this.H.setVisibility(8);
            this.x.setVisibility(8);
            return;
        }
        if (i == 2) {
            setTitle(R.string.mr_chooser_title);
            this.L.setVisibility(8);
            this.w.setVisibility(8);
            this.K.setVisibility(0);
            this.I.setVisibility(8);
            this.J.setVisibility(8);
            this.H.setVisibility(4);
            this.x.setVisibility(0);
            return;
        }
        if (i != 3) {
            return;
        }
        setTitle(R.string.mr_chooser_zero_routes_found_title);
        this.L.setVisibility(8);
        this.w.setVisibility(8);
        this.K.setVisibility(8);
        this.I.setVisibility(0);
        this.J.setVisibility(0);
        this.H.setVisibility(0);
        this.x.setVisibility(0);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.O = true;
        this.f.a(this.n, this.h, 1);
        f();
        c1 c1Var = this.Q;
        c1Var.removeMessages(2);
        c1Var.removeMessages(3);
        c1Var.removeMessages(1);
        c1Var.sendMessageDelayed(c1Var.obtainMessage(2), 5000L);
    }

    @Override // eq, hu2, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        String string;
        boolean z;
        super.onCreate(bundle);
        setContentView(R.layout.mr_chooser_dialog);
        this.r = new ArrayList();
        this.M = new m67(getContext(), this.r);
        this.s = (TextView) findViewById(R.id.mr_chooser_title);
        this.w = (TextView) findViewById(R.id.mr_chooser_searching);
        this.x = (RelativeLayout) findViewById(R.id.mr_chooser_wifi_warning_container);
        this.y = (TextView) findViewById(R.id.mr_chooser_wifi_warning_description);
        this.H = (TextView) findViewById(R.id.mr_chooser_wifi_learn_more);
        this.I = (LinearLayout) findViewById(R.id.mr_chooser_ok_button_container);
        this.J = (Button) findViewById(R.id.mr_chooser_ok_button);
        this.K = (ProgressBar) findViewById(R.id.mr_chooser_search_progress_bar);
        Context context = getContext();
        Boolean bool = r4f.a;
        byte b = 0;
        if (bool == null) {
            if (!r4f.c(context)) {
                PackageManager packageManager = context.getPackageManager();
                Boolean bool2 = r4f.e;
                if (bool2 == null) {
                    bool2 = Boolean.valueOf(packageManager.hasSystemFeature("android.hardware.type.watch"));
                    r4f.e = bool2;
                }
                if (!bool2.booleanValue() && !r4f.a(context) && !r4f.d(context)) {
                    z = true;
                    bool = Boolean.valueOf(z);
                    r4f.a = bool;
                }
            }
            z = false;
            bool = Boolean.valueOf(z);
            r4f.a = bool;
        }
        if (!bool.booleanValue()) {
            Boolean bool3 = r4f.c;
            if (bool3 == null) {
                SensorManager sensorManager = (SensorManager) context.getSystemService("sensor");
                bool3 = Boolean.valueOf((Build.VERSION.SDK_INT < 30 || sensorManager == null || sensorManager.getDefaultSensor(36) == null) ? false : true);
                r4f.c = bool3;
            }
            if (!bool3.booleanValue()) {
                if (r4f.c(context) || r4f.b(context.getResources())) {
                    string = context.getString(R.string.mr_chooser_wifi_warning_description_tablet);
                } else if (r4f.d(context)) {
                    string = context.getString(R.string.mr_chooser_wifi_warning_description_tv);
                } else {
                    PackageManager packageManager2 = context.getPackageManager();
                    Boolean bool4 = r4f.e;
                    if (bool4 == null) {
                        bool4 = Boolean.valueOf(packageManager2.hasSystemFeature("android.hardware.type.watch"));
                        r4f.e = bool4;
                    }
                    string = bool4.booleanValue() ? context.getString(R.string.mr_chooser_wifi_warning_description_watch) : r4f.a(context) ? context.getString(R.string.mr_chooser_wifi_warning_description_car) : context.getString(R.string.mr_chooser_wifi_warning_description_unknown);
                }
                this.y.setText(string);
                this.H.setMovementMethod(LinkMovementMethod.getInstance());
                this.J.setOnClickListener(new k67(this, b));
                ListView listView = (ListView) findViewById(R.id.mr_chooser_list);
                this.L = listView;
                listView.setAdapter((ListAdapter) this.M);
                this.L.setOnItemClickListener(this.M);
                this.L.setEmptyView(findViewById(android.R.id.empty));
                getWindow().setLayout(mff.a(getContext()), -2);
                getContext().registerReceiver(this.N, new IntentFilter("android.intent.action.SCREEN_OFF"));
            }
        }
        string = context.getString(R.string.mr_chooser_wifi_warning_description_phone);
        this.y.setText(string);
        this.H.setMovementMethod(LinkMovementMethod.getInstance());
        this.J.setOnClickListener(new k67(this, b));
        ListView listView2 = (ListView) findViewById(R.id.mr_chooser_list);
        this.L = listView2;
        listView2.setAdapter((ListAdapter) this.M);
        this.L.setOnItemClickListener(this.M);
        this.L.setEmptyView(findViewById(android.R.id.empty));
        getWindow().setLayout(mff.a(getContext()), -2);
        getContext().registerReceiver(this.N, new IntentFilter("android.intent.action.SCREEN_OFF"));
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        this.O = false;
        this.f.h(this.h);
        c1 c1Var = this.Q;
        c1Var.removeMessages(1);
        c1Var.removeMessages(2);
        c1Var.removeMessages(3);
        super.onDetachedFromWindow();
    }

    @Override // eq, android.app.Dialog
    public final void setTitle(CharSequence charSequence) {
        this.s.setText(charSequence);
    }

    @Override // eq, android.app.Dialog
    public final void setTitle(int i) {
        this.s.setText(i);
    }
}
