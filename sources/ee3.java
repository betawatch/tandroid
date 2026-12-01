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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class ee3 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final Object b;
    public final /* synthetic */ Object c;

    public ee3(o2c o2cVar) {
        this.a = (byte) 2;
        this.c = o2cVar;
        Context context = o2cVar.a.getContext();
        CharSequence charSequence = o2cVar.h;
        v8 v8Var = new v8();
        v8Var.e = TLObject.FLAG_12;
        v8Var.g = TLObject.FLAG_12;
        v8Var.l = null;
        v8Var.m = null;
        v8Var.n = false;
        v8Var.o = false;
        v8Var.p = 16;
        v8Var.i = context;
        v8Var.a = charSequence;
        this.b = v8Var;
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
                if (!yk3.E4) {
                    yk3.E4 = true;
                    SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
                    String str = "Blue";
                    String string = sharedPreferences.getString("lastDayTheme", "Blue");
                    if (ctb.O0(string) == null || ctb.O0(string).o()) {
                        string = "Blue";
                    }
                    String str2 = "Dark Blue";
                    String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
                    if (ctb.O0(string2) == null || !ctb.O0(string2).o()) {
                        string2 = "Dark Blue";
                    }
                    btb btbVar = ctb.I;
                    if (!string.equals(string2)) {
                        str2 = string2;
                    } else if (btbVar.o() || string.equals("Dark Blue") || string.equals("Night")) {
                        str2 = string2;
                        boolean o = ctb.I.o();
                        boolean z = !o;
                        btb O0 = o ? ctb.O0(str2) : ctb.O0(str);
                        r69 r69Var = ((ge3) this.c).d;
                        r69Var.K(o ? r69Var.e[0] - 1 : 0);
                        ((ge3) this.c).e.getImageView().d();
                        int[] iArr = {(((ge3) this.c).e.getImageView().getMeasuredWidth() / 2) + r6, mm9.v(3.0f, ((ge3) this.c).e.getImageView().getMeasuredHeight() / 2, r6)};
                        ((ge3) this.c).e.getImageView().getLocationInWindow(iArr);
                        int i = iArr[0];
                        int i2 = iArr[1];
                        nr7.e().k(nr7.w4, O0, Boolean.FALSE, iArr, -1, Boolean.valueOf(z), ((ge3) this.c).e.getImageView(), ((ge3) this.c).e, new fw2((Object) this, this.b, (byte) 27));
                        break;
                    }
                    str = string;
                    boolean o2 = ctb.I.o();
                    boolean z2 = !o2;
                    if (o2) {
                    }
                    r69 r69Var2 = ((ge3) this.c).d;
                    r69Var2.K(o2 ? r69Var2.e[0] - 1 : 0);
                    ((ge3) this.c).e.getImageView().d();
                    int[] iArr2 = {(((ge3) this.c).e.getImageView().getMeasuredWidth() / 2) + i, mm9.v(3.0f, ((ge3) this.c).e.getImageView().getMeasuredHeight() / 2, i2)};
                    ((ge3) this.c).e.getImageView().getLocationInWindow(iArr2);
                    int i3 = iArr2[0];
                    int i22 = iArr2[1];
                    nr7.e().k(nr7.w4, O0, Boolean.FALSE, iArr2, -1, Boolean.valueOf(z2), ((ge3) this.c).e.getImageView(), ((ge3) this.c).e, new fw2((Object) this, this.b, (byte) 27));
                }
                break;
            case 1:
                ny6 ny6Var = (ny6) this.c;
                py6 py6Var = ny6Var.z.r;
                nz6 nz6Var = (nz6) this.b;
                py6Var.E = nz6Var;
                nz6Var.l();
                ny6Var.w.setVisibility(4);
                ny6Var.x.setVisibility(0);
                break;
            case 2:
                o2c o2cVar = (o2c) this.c;
                Window.Callback callback = o2cVar.k;
                if (callback != null && o2cVar.l) {
                    callback.onMenuItemSelected(0, (v8) this.b);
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

    public /* synthetic */ ee3(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public ee3(Context context, Intent intent) {
        this.a = (byte) 3;
        this.b = context;
        this.c = intent;
    }
}
