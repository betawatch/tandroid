// default package

import android.content.Context;
import android.content.IntentFilter;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class jl {
    public static final Uri g = Uri.parse("content://androidx.car.app.connection");
    public final Context a;
    public final o17 b;
    public final Executor c;
    public final il d;
    public final AtomicBoolean e;
    public final AtomicBoolean f;

    public jl(Context context, o17 o17Var) {
        this.a = context.getApplicationContext();
        this.b = o17Var;
        Executor a = jf0.a();
        this.c = a;
        this.d = new il(this, (byte) 0);
        this.e = new AtomicBoolean();
        this.f = new AtomicBoolean();
        a.execute(new hl(this, (byte) 1));
    }

    public final /* synthetic */ void a() {
        IntentFilter intentFilter = new IntentFilter("androidx.car.app.connection.action.CAR_CONNECTION_UPDATED");
        int i = Build.VERSION.SDK_INT;
        il ilVar = this.d;
        Context context = this.a;
        if (i >= 33) {
            context.registerReceiver(ilVar, intentFilter, 2);
        } else {
            re.w(context, ilVar, intentFilter, 2);
        }
        b();
    }

    /* JADX WARN: Code restructure failed: missing block: B:5:0x001e, code lost:
    
        if (r4 != null) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b() {
        Cursor query;
        AtomicBoolean atomicBoolean = this.e;
        boolean z = atomicBoolean.get();
        boolean z2 = false;
        try {
            query = this.a.getContentResolver().query(g, new String[]{"CarConnectionState"}, null, null, null);
        } catch (Exception unused) {
        }
        if (query != null) {
            try {
                int columnIndex = query.getColumnIndex("CarConnectionState");
                if (columnIndex != -1 && query.moveToNext()) {
                    boolean z3 = query.getInt(columnIndex) != 0;
                    query.close();
                    z2 = z3;
                    atomicBoolean.set(z2);
                    if (z != z2 || this.f.get()) {
                    }
                    this.b.run();
                    return;
                }
            } finally {
            }
        }
        query.close();
        atomicBoolean.set(z2);
        if (z != z2) {
        }
    }
}
