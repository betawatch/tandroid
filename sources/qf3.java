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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class qf3 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final Object b;
    public final /* synthetic */ Object c;

    public qf3(lac lacVar) {
        this.a = (byte) 2;
        this.c = lacVar;
        Context context = lacVar.a.getContext();
        CharSequence charSequence = lacVar.h;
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
                if (!om3.F4) {
                    om3.F4 = true;
                    SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
                    String str = "Blue";
                    String string = sharedPreferences.getString("lastDayTheme", "Blue");
                    if (p0c.P0(string) == null || p0c.P0(string).o()) {
                        string = "Blue";
                    }
                    String str2 = "Dark Blue";
                    String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
                    if (p0c.P0(string2) == null || !p0c.P0(string2).o()) {
                        string2 = "Dark Blue";
                    }
                    o0c o0cVar = p0c.I;
                    if (!string.equals(string2)) {
                        str2 = string2;
                    } else if (o0cVar.o() || string.equals("Dark Blue") || string.equals("Night")) {
                        str2 = string2;
                        boolean o = p0c.I.o();
                        boolean z = !o;
                        o0c P0 = o ? p0c.P0(str2) : p0c.P0(str);
                        cd9 cd9Var = ((sf3) this.c).d;
                        cd9Var.L(o ? cd9Var.e[0] - 1 : 0);
                        ((sf3) this.c).e.getImageView().d();
                        int[] iArr = {(((sf3) this.c).e.getImageView().getMeasuredWidth() / 2) + r6, nu9.w(3.0f, ((sf3) this.c).e.getImageView().getMeasuredHeight() / 2, r6)};
                        ((sf3) this.c).e.getImageView().getLocationInWindow(iArr);
                        int i = iArr[0];
                        int i2 = iArr[1];
                        xw7.e().k(xw7.B4, P0, Boolean.FALSE, iArr, -1, Boolean.valueOf(z), ((sf3) this.c).e.getImageView(), ((sf3) this.c).e, new qy2((Object) this, this.b, (byte) 26));
                        break;
                    }
                    str = string;
                    boolean o2 = p0c.I.o();
                    boolean z2 = !o2;
                    if (o2) {
                    }
                    cd9 cd9Var2 = ((sf3) this.c).d;
                    cd9Var2.L(o2 ? cd9Var2.e[0] - 1 : 0);
                    ((sf3) this.c).e.getImageView().d();
                    int[] iArr2 = {(((sf3) this.c).e.getImageView().getMeasuredWidth() / 2) + i, nu9.w(3.0f, ((sf3) this.c).e.getImageView().getMeasuredHeight() / 2, i2)};
                    ((sf3) this.c).e.getImageView().getLocationInWindow(iArr2);
                    int i3 = iArr2[0];
                    int i22 = iArr2[1];
                    xw7.e().k(xw7.B4, P0, Boolean.FALSE, iArr2, -1, Boolean.valueOf(z2), ((sf3) this.c).e.getImageView(), ((sf3) this.c).e, new qy2((Object) this, this.b, (byte) 26));
                }
                break;
            case 1:
                t27 t27Var = (t27) this.c;
                v27 v27Var = t27Var.z.r;
                s37 s37Var = (s37) this.b;
                v27Var.E = s37Var;
                s37Var.l();
                t27Var.w.setVisibility(4);
                t27Var.x.setVisibility(0);
                break;
            case 2:
                lac lacVar = (lac) this.c;
                Window.Callback callback = lacVar.k;
                if (callback != null && lacVar.l) {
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

    public /* synthetic */ qf3(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public qf3(Context context, Intent intent) {
        this.a = (byte) 3;
        this.b = context;
        this.c = intent;
    }
}
