// default package

import android.content.Context;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.widget.ImageButton;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class p17 extends dq {
    public m27 E;
    public final long F;
    public long G;
    public final d1 H;
    public final o27 f;
    public final q07 h;
    public final Context n;
    public g27 r;
    public ArrayList s;
    public o17 w;
    public RecyclerView x;
    public boolean y;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public p17(Context context) {
        super(r3, r0 == 0 ? t4f.e(r3) : r0);
        ContextThemeWrapper a = t4f.a(context, false);
        int g = t4f.g(a, R.attr.mediaRouteTheme);
        this.r = g27.c;
        this.H = new d1(this, (byte) 8);
        Context context2 = getContext();
        this.f = o27.d(context2);
        this.h = new q07(this, (byte) 2);
        this.n = context2;
        this.F = context2.getResources().getInteger(R.integer.mr_update_routes_delay_ms);
    }

    public final void e() {
        if (this.E == null && this.y) {
            this.f.getClass();
            o27.b();
            ArrayList arrayList = new ArrayList(o27.c().j);
            int size = arrayList.size();
            while (true) {
                int i = size - 1;
                if (size <= 0) {
                    break;
                }
                m27 m27Var = (m27) arrayList.get(i);
                if (m27Var.d() || !m27Var.g || !m27Var.h(this.r)) {
                    arrayList.remove(i);
                }
                size = i;
            }
            Collections.sort(arrayList, s07.c);
            long uptimeMillis = SystemClock.uptimeMillis() - this.G;
            long j = this.F;
            if (uptimeMillis < j) {
                d1 d1Var = this.H;
                d1Var.removeMessages(1);
                d1Var.sendMessageAtTime(d1Var.obtainMessage(1, arrayList), this.G + j);
            } else {
                this.G = SystemClock.uptimeMillis();
                this.s.clear();
                this.s.addAll(arrayList);
                this.w.D();
            }
        }
    }

    public final void f(g27 g27Var) {
        if (g27Var == null) {
            gi6.j("selector must not be null");
            return;
        }
        if (this.r.equals(g27Var)) {
            return;
        }
        this.r = g27Var;
        if (this.y) {
            o27 o27Var = this.f;
            q07 q07Var = this.h;
            o27Var.h(q07Var);
            o27Var.a(g27Var, q07Var, 1);
        }
        e();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.y = true;
        this.f.a(this.r, this.h, 1);
        e();
    }

    @Override // dq, ct2, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.mr_picker_dialog);
        View decorView = getWindow().getDecorView();
        Context context = this.n;
        decorView.setBackgroundColor(context.getColor(t4f.h(context) ? R.color.mr_dynamic_dialog_background_light : R.color.mr_dynamic_dialog_background_dark));
        this.s = new ArrayList();
        ((ImageButton) findViewById(R.id.mr_picker_close_button)).setOnClickListener(new h6(this, (byte) 9));
        this.w = new o17(this);
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.mr_picker_list);
        this.x = recyclerView;
        recyclerView.setAdapter(this.w);
        this.x.setLayoutManager(new nb6());
        getWindow().setLayout(!context.getResources().getBoolean(R.bool.is_tablet) ? -1 : s4f.a(context), context.getResources().getBoolean(R.bool.is_tablet) ? -2 : -1);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.y = false;
        this.f.h(this.h);
        this.H.removeMessages(1);
    }
}
