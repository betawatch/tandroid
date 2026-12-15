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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class tf3 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final Object b;
    public final /* synthetic */ Object c;

    public tf3(l7c l7cVar) {
        this.a = (byte) 2;
        this.c = l7cVar;
        Context context = l7cVar.a.getContext();
        CharSequence charSequence = l7cVar.h;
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
                if (!nm3.F4) {
                    nm3.F4 = true;
                    SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
                    String str = "Blue";
                    String string = sharedPreferences.getString("lastDayTheme", "Blue");
                    if (vxb.O0(string) == null || vxb.O0(string).o()) {
                        string = "Blue";
                    }
                    String str2 = "Dark Blue";
                    String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
                    if (vxb.O0(string2) == null || !vxb.O0(string2).o()) {
                        string2 = "Dark Blue";
                    }
                    uxb uxbVar = vxb.I;
                    if (!string.equals(string2)) {
                        str2 = string2;
                    } else if (uxbVar.o() || string.equals("Dark Blue") || string.equals("Night")) {
                        str2 = string2;
                        boolean o = vxb.I.o();
                        boolean z = !o;
                        uxb O0 = o ? vxb.O0(str2) : vxb.O0(str);
                        ab9 ab9Var = ((vf3) this.c).d;
                        ab9Var.L(o ? ab9Var.e[0] - 1 : 0);
                        ((vf3) this.c).e.getImageView().d();
                        int[] iArr = {(((vf3) this.c).e.getImageView().getMeasuredWidth() / 2) + r6, ms9.v(3.0f, ((vf3) this.c).e.getImageView().getMeasuredHeight() / 2, r6)};
                        ((vf3) this.c).e.getImageView().getLocationInWindow(iArr);
                        int i = iArr[0];
                        int i2 = iArr[1];
                        ov7.e().k(ov7.y4, O0, Boolean.FALSE, iArr, -1, Boolean.valueOf(z), ((vf3) this.c).e.getImageView(), ((vf3) this.c).e, new ty2((Object) this, this.b, (byte) 26));
                        break;
                    }
                    str = string;
                    boolean o2 = vxb.I.o();
                    boolean z2 = !o2;
                    if (o2) {
                    }
                    ab9 ab9Var2 = ((vf3) this.c).d;
                    ab9Var2.L(o2 ? ab9Var2.e[0] - 1 : 0);
                    ((vf3) this.c).e.getImageView().d();
                    int[] iArr2 = {(((vf3) this.c).e.getImageView().getMeasuredWidth() / 2) + i, ms9.v(3.0f, ((vf3) this.c).e.getImageView().getMeasuredHeight() / 2, i2)};
                    ((vf3) this.c).e.getImageView().getLocationInWindow(iArr2);
                    int i3 = iArr2[0];
                    int i22 = iArr2[1];
                    ov7.e().k(ov7.y4, O0, Boolean.FALSE, iArr2, -1, Boolean.valueOf(z2), ((vf3) this.c).e.getImageView(), ((vf3) this.c).e, new ty2((Object) this, this.b, (byte) 26));
                }
                break;
            case 1:
                k17 k17Var = (k17) this.c;
                m17 m17Var = k17Var.z.r;
                j27 j27Var = (j27) this.b;
                m17Var.E = j27Var;
                j27Var.l();
                k17Var.w.setVisibility(4);
                k17Var.x.setVisibility(0);
                break;
            case 2:
                l7c l7cVar = (l7c) this.c;
                Window.Callback callback = l7cVar.k;
                if (callback != null && l7cVar.l) {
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

    public /* synthetic */ tf3(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public tf3(Context context, Intent intent) {
        this.a = (byte) 3;
        this.b = context;
        this.c = intent;
    }
}
