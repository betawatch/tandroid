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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class az6 extends rq {
    public xz6 H;
    public final long I;
    public long J;
    public final c1 K;
    public final zz6 f;
    public final cy6 h;
    public final Context n;
    public rz6 r;
    public ArrayList s;
    public zy6 w;
    public RecyclerView x;
    public boolean y;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public az6(Context context) {
        super(r3, r0 == 0 ? v3i.e(r3) : r0);
        ContextThemeWrapper a = v3i.a(context, false);
        int g = v3i.g(a, R.attr.mediaRouteTheme);
        this.r = rz6.c;
        this.K = new c1(this, (byte) 8);
        Context context2 = getContext();
        this.f = zz6.d(context2);
        this.h = new cy6(this, (byte) 2);
        this.n = context2;
        this.I = context2.getResources().getInteger(R.integer.mr_update_routes_delay_ms);
    }

    public final void e() {
        if (this.H == null && this.y) {
            this.f.getClass();
            zz6.b();
            ArrayList arrayList = new ArrayList(zz6.c().j);
            int size = arrayList.size();
            while (true) {
                int i = size - 1;
                if (size <= 0) {
                    break;
                }
                xz6 xz6Var = (xz6) arrayList.get(i);
                if (xz6Var.d() || !xz6Var.g || !xz6Var.h(this.r)) {
                    arrayList.remove(i);
                }
                size = i;
            }
            Collections.sort(arrayList, ey6.c);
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

    public final void f(rz6 rz6Var) {
        if (rz6Var == null) {
            qf6.j("selector must not be null");
            return;
        }
        if (this.r.equals(rz6Var)) {
            return;
        }
        this.r = rz6Var;
        if (this.y) {
            zz6 zz6Var = this.f;
            cy6 cy6Var = this.h;
            zz6Var.h(cy6Var);
            zz6Var.a(rz6Var, cy6Var, 1);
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

    @Override // rq, yq2, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.mr_picker_dialog);
        View decorView = getWindow().getDecorView();
        Context context = this.n;
        decorView.setBackgroundColor(context.getColor(v3i.h(context) ? R.color.mr_dynamic_dialog_background_light : R.color.mr_dynamic_dialog_background_dark));
        this.s = new ArrayList();
        ((ImageButton) findViewById(R.id.mr_picker_close_button)).setOnClickListener(new i6(this, (byte) 10));
        this.w = new zy6(this);
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.mr_picker_list);
        this.x = recyclerView;
        recyclerView.setAdapter(this.w);
        this.x.setLayoutManager(new l86());
        getWindow().setLayout(!context.getResources().getBoolean(R.bool.is_tablet) ? -1 : u3i.a(context), context.getResources().getBoolean(R.bool.is_tablet) ? -2 : -1);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.y = false;
        this.f.h(this.h);
        this.K.removeMessages(1);
    }
}
