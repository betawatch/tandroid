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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class if3 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final Object b;
    public final /* synthetic */ Object c;

    public if3(y5c y5cVar) {
        this.a = (byte) 2;
        this.c = y5cVar;
        Context context = y5cVar.a.getContext();
        CharSequence charSequence = y5cVar.h;
        x8 x8Var = new x8();
        x8Var.e = TLObject.FLAG_12;
        x8Var.g = TLObject.FLAG_12;
        x8Var.l = null;
        x8Var.m = null;
        x8Var.n = false;
        x8Var.o = false;
        x8Var.p = 16;
        x8Var.i = context;
        x8Var.a = charSequence;
        this.b = x8Var;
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
                if (!bm3.F4) {
                    bm3.F4 = true;
                    SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
                    String str = "Blue";
                    String string = sharedPreferences.getString("lastDayTheme", "Blue");
                    if (nwb.P0(string) == null || nwb.P0(string).o()) {
                        string = "Blue";
                    }
                    String str2 = "Dark Blue";
                    String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
                    if (nwb.P0(string2) == null || !nwb.P0(string2).o()) {
                        string2 = "Dark Blue";
                    }
                    mwb mwbVar = nwb.I;
                    if (!string.equals(string2)) {
                        str2 = string2;
                    } else if (mwbVar.o() || string.equals("Dark Blue") || string.equals("Night")) {
                        str2 = string2;
                        boolean o = nwb.I.o();
                        boolean z = !o;
                        mwb P0 = o ? nwb.P0(str2) : nwb.P0(str);
                        ia9 ia9Var = ((kf3) this.c).d;
                        ia9Var.L(o ? ia9Var.e[0] - 1 : 0);
                        ((kf3) this.c).e.getImageView().d();
                        int[] iArr = {(((kf3) this.c).e.getImageView().getMeasuredWidth() / 2) + r6, op9.w(3.0f, ((kf3) this.c).e.getImageView().getMeasuredHeight() / 2, r6)};
                        ((kf3) this.c).e.getImageView().getLocationInWindow(iArr);
                        int i = iArr[0];
                        int i2 = iArr[1];
                        dv7.e().k(dv7.y4, P0, Boolean.FALSE, iArr, -1, Boolean.valueOf(z), ((kf3) this.c).e.getImageView(), ((kf3) this.c).e, new ix2((Object) this, this.b, (byte) 28));
                        break;
                    }
                    str = string;
                    boolean o2 = nwb.I.o();
                    boolean z2 = !o2;
                    if (o2) {
                    }
                    ia9 ia9Var2 = ((kf3) this.c).d;
                    ia9Var2.L(o2 ? ia9Var2.e[0] - 1 : 0);
                    ((kf3) this.c).e.getImageView().d();
                    int[] iArr2 = {(((kf3) this.c).e.getImageView().getMeasuredWidth() / 2) + i, op9.w(3.0f, ((kf3) this.c).e.getImageView().getMeasuredHeight() / 2, i2)};
                    ((kf3) this.c).e.getImageView().getLocationInWindow(iArr2);
                    int i3 = iArr2[0];
                    int i22 = iArr2[1];
                    dv7.e().k(dv7.y4, P0, Boolean.FALSE, iArr2, -1, Boolean.valueOf(z2), ((kf3) this.c).e.getImageView(), ((kf3) this.c).e, new ix2((Object) this, this.b, (byte) 28));
                }
                break;
            case 1:
                c17 c17Var = (c17) this.c;
                e17 e17Var = c17Var.z.r;
                b27 b27Var = (b27) this.b;
                e17Var.E = b27Var;
                b27Var.l();
                c17Var.w.setVisibility(4);
                c17Var.x.setVisibility(0);
                break;
            case 2:
                y5c y5cVar = (y5c) this.c;
                Window.Callback callback = y5cVar.k;
                if (callback != null && y5cVar.l) {
                    callback.onMenuItemSelected(0, (x8) this.b);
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

    public /* synthetic */ if3(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public if3(Context context, Intent intent) {
        this.a = (byte) 3;
        this.b = context;
        this.c = intent;
    }
}
