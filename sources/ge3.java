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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class ge3 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final Object b;
    public final /* synthetic */ Object c;

    public ge3(k0c k0cVar) {
        this.a = (byte) 2;
        this.c = k0cVar;
        Context context = k0cVar.a.getContext();
        CharSequence charSequence = k0cVar.h;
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
                if (!bl3.E4) {
                    bl3.E4 = true;
                    SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
                    String str = "Blue";
                    String string = sharedPreferences.getString("lastDayTheme", "Blue");
                    if (brb.O0(string) == null || brb.O0(string).o()) {
                        string = "Blue";
                    }
                    String str2 = "Dark Blue";
                    String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
                    if (brb.O0(string2) == null || !brb.O0(string2).o()) {
                        string2 = "Dark Blue";
                    }
                    arb arbVar = brb.I;
                    if (!string.equals(string2)) {
                        str2 = string2;
                    } else if (arbVar.o() || string.equals("Dark Blue") || string.equals("Night")) {
                        str2 = string2;
                        boolean o = brb.I.o();
                        boolean z = !o;
                        arb O0 = o ? brb.O0(str2) : brb.O0(str);
                        q49 q49Var = ((ie3) this.c).d;
                        q49Var.K(o ? q49Var.e[0] - 1 : 0);
                        ((ie3) this.c).e.getImageView().d();
                        int[] iArr = {(((ie3) this.c).e.getImageView().getMeasuredWidth() / 2) + r6, mk9.w(3.0f, ((ie3) this.c).e.getImageView().getMeasuredHeight() / 2, r6)};
                        ((ie3) this.c).e.getImageView().getLocationInWindow(iArr);
                        int i = iArr[0];
                        int i2 = iArr[1];
                        op7.e().k(op7.w4, O0, Boolean.FALSE, iArr, -1, Boolean.valueOf(z), ((ie3) this.c).e.getImageView(), ((ie3) this.c).e, new hw2((Object) this, this.b, (byte) 29));
                        break;
                    }
                    str = string;
                    boolean o2 = brb.I.o();
                    boolean z2 = !o2;
                    if (o2) {
                    }
                    q49 q49Var2 = ((ie3) this.c).d;
                    q49Var2.K(o2 ? q49Var2.e[0] - 1 : 0);
                    ((ie3) this.c).e.getImageView().d();
                    int[] iArr2 = {(((ie3) this.c).e.getImageView().getMeasuredWidth() / 2) + i, mk9.w(3.0f, ((ie3) this.c).e.getImageView().getMeasuredHeight() / 2, i2)};
                    ((ie3) this.c).e.getImageView().getLocationInWindow(iArr2);
                    int i3 = iArr2[0];
                    int i22 = iArr2[1];
                    op7.e().k(op7.w4, O0, Boolean.FALSE, iArr2, -1, Boolean.valueOf(z2), ((ie3) this.c).e.getImageView(), ((ie3) this.c).e, new hw2((Object) this, this.b, (byte) 29));
                }
                break;
            case 1:
                hx6 hx6Var = (hx6) this.c;
                jx6 jx6Var = hx6Var.z.r;
                gy6 gy6Var = (gy6) this.b;
                jx6Var.E = gy6Var;
                gy6Var.l();
                hx6Var.w.setVisibility(4);
                hx6Var.x.setVisibility(0);
                break;
            case 2:
                k0c k0cVar = (k0c) this.c;
                Window.Callback callback = k0cVar.k;
                if (callback != null && k0cVar.l) {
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

    public /* synthetic */ ge3(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public ge3(Context context, Intent intent) {
        this.a = (byte) 3;
        this.b = context;
        this.c = intent;
    }
}
