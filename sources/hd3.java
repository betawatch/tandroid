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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class hd3 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final Object b;
    public final /* synthetic */ Object c;

    public hd3(a0c a0cVar) {
        this.a = (byte) 2;
        this.c = a0cVar;
        Context context = a0cVar.a.getContext();
        CharSequence charSequence = a0cVar.h;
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
                if (!dk3.E4) {
                    dk3.E4 = true;
                    SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
                    String str = "Blue";
                    String string = sharedPreferences.getString("lastDayTheme", "Blue");
                    if (pqb.O0(string) == null || pqb.O0(string).o()) {
                        string = "Blue";
                    }
                    String str2 = "Dark Blue";
                    String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
                    if (pqb.O0(string2) == null || !pqb.O0(string2).o()) {
                        string2 = "Dark Blue";
                    }
                    oqb oqbVar = pqb.I;
                    if (!string.equals(string2)) {
                        str2 = string2;
                    } else if (oqbVar.o() || string.equals("Dark Blue") || string.equals("Night")) {
                        str2 = string2;
                        boolean o = pqb.I.o();
                        boolean z = !o;
                        oqb O0 = o ? pqb.O0(str2) : pqb.O0(str);
                        j49 j49Var = ((jd3) this.c).d;
                        j49Var.K(o ? j49Var.e[0] - 1 : 0);
                        ((jd3) this.c).e.getImageView().d();
                        int[] iArr = {(((jd3) this.c).e.getImageView().getMeasuredWidth() / 2) + r6, ck9.w(3.0f, ((jd3) this.c).e.getImageView().getMeasuredHeight() / 2, r6)};
                        ((jd3) this.c).e.getImageView().getLocationInWindow(iArr);
                        int i = iArr[0];
                        int i2 = iArr[1];
                        ep7.e().k(ep7.w4, O0, Boolean.FALSE, iArr, -1, Boolean.valueOf(z), ((jd3) this.c).e.getImageView(), ((jd3) this.c).e, new kv2((Object) this, this.b, (byte) 28));
                        break;
                    }
                    str = string;
                    boolean o2 = pqb.I.o();
                    boolean z2 = !o2;
                    if (o2) {
                    }
                    j49 j49Var2 = ((jd3) this.c).d;
                    j49Var2.K(o2 ? j49Var2.e[0] - 1 : 0);
                    ((jd3) this.c).e.getImageView().d();
                    int[] iArr2 = {(((jd3) this.c).e.getImageView().getMeasuredWidth() / 2) + i, ck9.w(3.0f, ((jd3) this.c).e.getImageView().getMeasuredHeight() / 2, i2)};
                    ((jd3) this.c).e.getImageView().getLocationInWindow(iArr2);
                    int i3 = iArr2[0];
                    int i22 = iArr2[1];
                    ep7.e().k(ep7.w4, O0, Boolean.FALSE, iArr2, -1, Boolean.valueOf(z2), ((jd3) this.c).e.getImageView(), ((jd3) this.c).e, new kv2((Object) this, this.b, (byte) 28));
                }
                break;
            case 1:
                nw6 nw6Var = (nw6) this.c;
                pw6 pw6Var = nw6Var.z.r;
                nx6 nx6Var = (nx6) this.b;
                pw6Var.E = nx6Var;
                nx6Var.l();
                nw6Var.w.setVisibility(4);
                nw6Var.x.setVisibility(0);
                break;
            case 2:
                a0c a0cVar = (a0c) this.c;
                Window.Callback callback = a0cVar.k;
                if (callback != null && a0cVar.l) {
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

    public /* synthetic */ hd3(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public hd3(Context context, Intent intent) {
        this.a = (byte) 3;
        this.b = context;
        this.c = intent;
    }
}
