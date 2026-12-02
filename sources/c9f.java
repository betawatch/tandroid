// default package

import android.content.Context;
import com.google.android.gms.tasks.Task;
import java.util.HashMap;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class c9f {
    public static atf j;
    public static final nhd k;
    public final String a;
    public final String b;
    public final h8f c;
    public final apa d;
    public final Task e;
    public final Task f;
    public final String g;
    public final int h;
    public final HashMap i = new HashMap();

    static {
        Object[] objArr = {"optional-module-barcode", "com.google.android.gms.vision.barcode"};
        objArr[0].getClass();
        objArr[1].getClass();
        k = new nhd(objArr);
    }

    public c9f(Context context, apa apaVar, h8f h8fVar, String str) {
        this.a = context.getPackageName();
        this.b = xo2.a(context);
        this.d = apaVar;
        this.c = h8fVar;
        raf.n();
        this.g = str;
        if9.I0();
        this.e = if9.O0(new yk7(this, (byte) 5));
        if9.I0();
        apaVar.getClass();
        this.f = if9.O0(new r8f(apaVar, (byte) 0));
        nhd nhdVar = k;
        this.h = nhdVar.containsKey(str) ? xu3.d(context, (String) nhdVar.get(str), false) : -1;
    }
}
