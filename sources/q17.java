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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class q17 extends pq {
    public o27 H;
    public final long I;
    public long J;
    public final c1 K;
    public final q27 f;
    public final s07 h;
    public final Context n;
    public i27 r;
    public ArrayList s;
    public p17 w;
    public RecyclerView x;
    public boolean y;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public q17(Context context) {
        super(r3, r0 == 0 ? csh.e(r3) : r0);
        ContextThemeWrapper a = csh.a(context, false);
        int g = csh.g(a, R.attr.mediaRouteTheme);
        this.r = i27.c;
        this.K = new c1(this, (byte) 8);
        Context context2 = getContext();
        this.f = q27.d(context2);
        this.h = new s07(this, (byte) 2);
        this.n = context2;
        this.I = context2.getResources().getInteger(R.integer.mr_update_routes_delay_ms);
    }

    public final void e() {
        if (this.H == null && this.y) {
            this.f.getClass();
            q27.b();
            ArrayList arrayList = new ArrayList(q27.c().j);
            int size = arrayList.size();
            while (true) {
                int i = size - 1;
                if (size <= 0) {
                    break;
                }
                o27 o27Var = (o27) arrayList.get(i);
                if (o27Var.d() || !o27Var.g || !o27Var.h(this.r)) {
                    arrayList.remove(i);
                }
                size = i;
            }
            Collections.sort(arrayList, u07.c);
            long uptimeMillis = SystemClock.uptimeMillis() - this.J;
            long j = this.I;
            if (uptimeMillis < j) {
                c1 c1Var = this.K;
                c1Var.removeMessages(1);
                c1Var.sendMessageAtTime(c1Var.obtainMessage(1, arrayList), this.J + j);
            } else {
                this.J = SystemClock.uptimeMillis();
                this.s.clear();
                this.s.addAll(arrayList);
                this.w.D();
            }
        }
    }

    public final void f(i27 i27Var) {
        if (i27Var == null) {
            ji6.l("selector must not be null");
            return;
        }
        if (this.r.equals(i27Var)) {
            return;
        }
        this.r = i27Var;
        if (this.y) {
            q27 q27Var = this.f;
            s07 s07Var = this.h;
            q27Var.h(s07Var);
            q27Var.a(i27Var, s07Var, 1);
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

    @Override // pq, ns2, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.mr_picker_dialog);
        View decorView = getWindow().getDecorView();
        Context context = this.n;
        decorView.setBackgroundColor(context.getColor(csh.h(context) ? R.color.mr_dynamic_dialog_background_light : R.color.mr_dynamic_dialog_background_dark));
        this.s = new ArrayList();
        ((ImageButton) findViewById(R.id.mr_picker_close_button)).setOnClickListener(new g6(this, (byte) 10));
        this.w = new p17(this);
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.mr_picker_list);
        this.x = recyclerView;
        recyclerView.setAdapter(this.w);
        this.x.setLayoutManager(new tb6());
        getWindow().setLayout(!context.getResources().getBoolean(R.bool.is_tablet) ? -1 : bsh.a(context), context.getResources().getBoolean(R.bool.is_tablet) ? -2 : -1);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.y = false;
        this.f.h(this.h);
        this.K.removeMessages(1);
    }
}
