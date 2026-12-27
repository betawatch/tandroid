// default package

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.util.Log;
import android.view.View;
import android.view.Window;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class mi3 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final Object b;
    public final /* synthetic */ Object c;

    public mi3(a0e a0eVar) {
        this.a = (byte) 2;
        this.c = a0eVar;
        Context context = a0eVar.a.getContext();
        CharSequence charSequence = a0eVar.h;
        y8 y8Var = new y8();
        y8Var.e = TLObject.FLAG_12;
        y8Var.g = TLObject.FLAG_12;
        y8Var.l = null;
        y8Var.m = null;
        y8Var.n = false;
        y8Var.o = false;
        y8Var.p = 16;
        y8Var.i = context;
        y8Var.a = charSequence;
        this.b = y8Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00be  */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                if (!yp3.I4) {
                    yp3.I4 = true;
                    SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
                    String str = "Blue";
                    String string = sharedPreferences.getString("lastDayTheme", "Blue");
                    if (fqd.Q0(string) == null || fqd.Q0(string).o()) {
                        string = "Blue";
                    }
                    String str2 = "Dark Blue";
                    String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
                    if (fqd.Q0(string2) == null || !fqd.Q0(string2).o()) {
                        string2 = "Dark Blue";
                    }
                    eqd eqdVar = fqd.I;
                    if (!string.equals(string2)) {
                        str2 = string2;
                    } else if (eqdVar.o() || string.equals("Dark Blue") || string.equals("Night")) {
                        str2 = string2;
                        boolean o = fqd.I.o();
                        boolean z = !o;
                        eqd Q0 = o ? fqd.Q0(str2) : fqd.Q0(str);
                        qi9 qi9Var = ((oi3) this.c).d;
                        qi9Var.L(o ? qi9Var.e[0] - 1 : 0);
                        ((oi3) this.c).e.getImageView().d();
                        int[] iArr = {(((oi3) this.c).e.getImageView().getMeasuredWidth() / 2) + r6, dd9.v(3.0f, ((oi3) this.c).e.getImageView().getMeasuredHeight() / 2, r6)};
                        ((oi3) this.c).e.getImageView().getLocationInWindow(iArr);
                        int i = iArr[0];
                        int i2 = iArr[1];
                        q28.e().k(q28.C4, Q0, Boolean.FALSE, iArr, -1, Boolean.valueOf(z), ((oi3) this.c).e.getImageView(), ((oi3) this.c).e, new rz2((Object) this, this.b, (byte) 28));
                        break;
                    }
                    str = string;
                    boolean o2 = fqd.I.o();
                    boolean z2 = !o2;
                    if (o2) {
                    }
                    qi9 qi9Var2 = ((oi3) this.c).d;
                    qi9Var2.L(o2 ? qi9Var2.e[0] - 1 : 0);
                    ((oi3) this.c).e.getImageView().d();
                    int[] iArr2 = {(((oi3) this.c).e.getImageView().getMeasuredWidth() / 2) + i, dd9.v(3.0f, ((oi3) this.c).e.getImageView().getMeasuredHeight() / 2, i2)};
                    ((oi3) this.c).e.getImageView().getLocationInWindow(iArr2);
                    int i3 = iArr2[0];
                    int i22 = iArr2[1];
                    q28.e().k(q28.C4, Q0, Boolean.FALSE, iArr2, -1, Boolean.valueOf(z2), ((oi3) this.c).e.getImageView(), ((oi3) this.c).e, new rz2((Object) this, this.b, (byte) 28));
                }
                break;
            case 1:
                y77 y77Var = (y77) this.c;
                a87 a87Var = y77Var.z.r;
                x87 x87Var = (x87) this.b;
                a87Var.H = x87Var;
                x87Var.l();
                y77Var.w.setVisibility(4);
                y77Var.x.setVisibility(0);
                break;
            case 2:
                a0e a0eVar = (a0e) this.c;
                Window.Callback callback = a0eVar.k;
                if (callback != null && a0eVar.l) {
                    callback.onMenuItemSelected(0, (y8) this.b);
                    break;
                }
                break;
            default:
                try {
                    ((Context) this.b).startActivity((Intent) this.c);
                    break;
                } catch (ActivityNotFoundException e) {
                    Log.e("DeferredLifecycleHelper", "Failed to start resolution intent", e);
                    return;
                }
        }
    }

    public /* synthetic */ mi3(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public mi3(Context context, Intent intent) {
        this.a = (byte) 3;
        this.b = context;
        this.c = intent;
    }
}
