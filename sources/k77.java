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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class k77 extends eq {
    public h87 H;
    public final long I;
    public long J;
    public final c1 K;
    public final j87 f;
    public final l67 h;
    public final Context n;
    public b87 r;
    public ArrayList s;
    public j77 w;
    public RecyclerView x;
    public boolean y;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public k77(Context context) {
        super(r3, r0 == 0 ? nff.e(r3) : r0);
        ContextThemeWrapper a = nff.a(context, false);
        int g = nff.g(a, R.attr.mediaRouteTheme);
        this.r = b87.c;
        this.K = new c1(this, (byte) 8);
        Context context2 = getContext();
        this.f = j87.d(context2);
        this.h = new l67(this, (byte) 2);
        this.n = context2;
        this.I = context2.getResources().getInteger(R.integer.mr_update_routes_delay_ms);
    }

    public final void e() {
        if (this.H == null && this.y) {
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
                if (h87Var.d() || !h87Var.g || !h87Var.h(this.r)) {
                    arrayList.remove(i);
                }
                size = i;
            }
            Collections.sort(arrayList, n67.c);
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

    public final void f(b87 b87Var) {
        if (b87Var == null) {
            nn6.k("selector must not be null");
            return;
        }
        if (this.r.equals(b87Var)) {
            return;
        }
        this.r = b87Var;
        if (this.y) {
            j87 j87Var = this.f;
            l67 l67Var = this.h;
            j87Var.h(l67Var);
            j87Var.a(b87Var, l67Var, 1);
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

    @Override // eq, hu2, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.mr_picker_dialog);
        View decorView = getWindow().getDecorView();
        Context context = this.n;
        decorView.setBackgroundColor(context.getColor(nff.h(context) ? R.color.mr_dynamic_dialog_background_light : R.color.mr_dynamic_dialog_background_dark));
        this.s = new ArrayList();
        ((ImageButton) findViewById(R.id.mr_picker_close_button)).setOnClickListener(new h6(this, (byte) 9));
        this.w = new j77(this);
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.mr_picker_list);
        this.x = recyclerView;
        recyclerView.setAdapter(this.w);
        this.x.setLayoutManager(new ug6());
        getWindow().setLayout(!context.getResources().getBoolean(R.bool.is_tablet) ? -1 : mff.a(context), context.getResources().getBoolean(R.bool.is_tablet) ? -2 : -1);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.y = false;
        this.f.h(this.h);
        this.K.removeMessages(1);
    }
}
