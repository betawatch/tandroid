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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class gf3 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final Object b;
    public final /* synthetic */ Object c;

    public gf3(s5c s5cVar) {
        this.a = (byte) 2;
        this.c = s5cVar;
        Context context = s5cVar.a.getContext();
        CharSequence charSequence = s5cVar.h;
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
                if (!am3.F4) {
                    am3.F4 = true;
                    SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
                    String str = "Blue";
                    String string = sharedPreferences.getString("lastDayTheme", "Blue");
                    if (jwb.P0(string) == null || jwb.P0(string).o()) {
                        string = "Blue";
                    }
                    String str2 = "Dark Blue";
                    String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
                    if (jwb.P0(string2) == null || !jwb.P0(string2).o()) {
                        string2 = "Dark Blue";
                    }
                    iwb iwbVar = jwb.I;
                    if (!string.equals(string2)) {
                        str2 = string2;
                    } else if (iwbVar.o() || string.equals("Dark Blue") || string.equals("Night")) {
                        str2 = string2;
                        boolean o = jwb.I.o();
                        boolean z = !o;
                        iwb P0 = o ? jwb.P0(str2) : jwb.P0(str);
                        z99 z99Var = ((if3) this.c).d;
                        z99Var.L(o ? z99Var.e[0] - 1 : 0);
                        ((if3) this.c).e.getImageView().d();
                        int[] iArr = {(((if3) this.c).e.getImageView().getMeasuredWidth() / 2) + r6, gp9.w(3.0f, ((if3) this.c).e.getImageView().getMeasuredHeight() / 2, r6)};
                        ((if3) this.c).e.getImageView().getLocationInWindow(iArr);
                        int i = iArr[0];
                        int i2 = iArr[1];
                        ru7.e().k(ru7.y4, P0, Boolean.FALSE, iArr, -1, Boolean.valueOf(z), ((if3) this.c).e.getImageView(), ((if3) this.c).e, new gx2((Object) this, this.b, (byte) 28));
                        break;
                    }
                    str = string;
                    boolean o2 = jwb.I.o();
                    boolean z2 = !o2;
                    if (o2) {
                    }
                    z99 z99Var2 = ((if3) this.c).d;
                    z99Var2.L(o2 ? z99Var2.e[0] - 1 : 0);
                    ((if3) this.c).e.getImageView().d();
                    int[] iArr2 = {(((if3) this.c).e.getImageView().getMeasuredWidth() / 2) + i, gp9.w(3.0f, ((if3) this.c).e.getImageView().getMeasuredHeight() / 2, i2)};
                    ((if3) this.c).e.getImageView().getLocationInWindow(iArr2);
                    int i3 = iArr2[0];
                    int i22 = iArr2[1];
                    ru7.e().k(ru7.y4, P0, Boolean.FALSE, iArr2, -1, Boolean.valueOf(z2), ((if3) this.c).e.getImageView(), ((if3) this.c).e, new gx2((Object) this, this.b, (byte) 28));
                }
                break;
            case 1:
                q07 q07Var = (q07) this.c;
                s07 s07Var = q07Var.z.r;
                p17 p17Var = (p17) this.b;
                s07Var.E = p17Var;
                p17Var.l();
                q07Var.w.setVisibility(4);
                q07Var.x.setVisibility(0);
                break;
            case 2:
                s5c s5cVar = (s5c) this.c;
                Window.Callback callback = s5cVar.k;
                if (callback != null && s5cVar.l) {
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

    public /* synthetic */ gf3(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public gf3(Context context, Intent intent) {
        this.a = (byte) 3;
        this.b = context;
        this.c = intent;
    }
}
