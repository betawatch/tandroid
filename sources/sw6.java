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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class sw6 extends rq {
    public qx6 H;
    public final long I;
    public long J;
    public final c1 K;
    public final sx6 f;
    public final uv6 h;
    public final Context n;
    public kx6 r;
    public ArrayList s;
    public rw6 w;
    public RecyclerView x;
    public boolean y;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public sw6(Context context) {
        super(r3, r0 == 0 ? z3i.e(r3) : r0);
        ContextThemeWrapper a = z3i.a(context, false);
        int g = z3i.g(a, R.attr.mediaRouteTheme);
        this.r = kx6.c;
        this.K = new c1(this, (byte) 8);
        Context context2 = getContext();
        this.f = sx6.d(context2);
        this.h = new uv6(this, (byte) 2);
        this.n = context2;
        this.I = context2.getResources().getInteger(R.integer.mr_update_routes_delay_ms);
    }

    public final void e() {
        if (this.H == null && this.y) {
            this.f.getClass();
            sx6.b();
            ArrayList arrayList = new ArrayList(sx6.c().j);
            int size = arrayList.size();
            while (true) {
                int i = size - 1;
                if (size <= 0) {
                    break;
                }
                qx6 qx6Var = (qx6) arrayList.get(i);
                if (qx6Var.d() || !qx6Var.g || !qx6Var.h(this.r)) {
                    arrayList.remove(i);
                }
                size = i;
            }
            Collections.sort(arrayList, wv6.c);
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

    public final void f(kx6 kx6Var) {
        if (kx6Var == null) {
            ld6.l("selector must not be null");
            return;
        }
        if (this.r.equals(kx6Var)) {
            return;
        }
        this.r = kx6Var;
        if (this.y) {
            sx6 sx6Var = this.f;
            uv6 uv6Var = this.h;
            sx6Var.h(uv6Var);
            sx6Var.a(kx6Var, uv6Var, 1);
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

    @Override // rq, cq2, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.mr_picker_dialog);
        View decorView = getWindow().getDecorView();
        Context context = this.n;
        decorView.setBackgroundColor(context.getColor(z3i.h(context) ? R.color.mr_dynamic_dialog_background_light : R.color.mr_dynamic_dialog_background_dark));
        this.s = new ArrayList();
        ((ImageButton) findViewById(R.id.mr_picker_close_button)).setOnClickListener(new i6(this, (byte) 10));
        this.w = new rw6(this);
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.mr_picker_list);
        this.x = recyclerView;
        recyclerView.setAdapter(this.w);
        this.x.setLayoutManager(new h66());
        getWindow().setLayout(!context.getResources().getBoolean(R.bool.is_tablet) ? -1 : y3i.a(context), context.getResources().getBoolean(R.bool.is_tablet) ? -2 : -1);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.y = false;
        this.f.h(this.h);
        this.K.removeMessages(1);
    }
}
