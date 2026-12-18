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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class rh3 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final Object b;
    public final /* synthetic */ Object c;

    public rh3(dgc dgcVar) {
        this.a = (byte) 2;
        this.c = dgcVar;
        Context context = dgcVar.a.getContext();
        CharSequence charSequence = dgcVar.h;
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
                if (!bp3.I4) {
                    bp3.I4 = true;
                    SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
                    String str = "Blue";
                    String string = sharedPreferences.getString("lastDayTheme", "Blue");
                    if (j6c.O0(string) == null || j6c.O0(string).o()) {
                        string = "Blue";
                    }
                    String str2 = "Dark Blue";
                    String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
                    if (j6c.O0(string2) == null || !j6c.O0(string2).o()) {
                        string2 = "Dark Blue";
                    }
                    i6c i6cVar = j6c.I;
                    if (!string.equals(string2)) {
                        str2 = string2;
                    } else if (i6cVar.o() || string.equals("Dark Blue") || string.equals("Night")) {
                        str2 = string2;
                        boolean o = j6c.I.o();
                        boolean z = !o;
                        i6c O0 = o ? j6c.O0(str2) : j6c.O0(str);
                        bi9 bi9Var = ((th3) this.c).d;
                        bi9Var.L(o ? bi9Var.e[0] - 1 : 0);
                        ((th3) this.c).e.getImageView().d();
                        int[] iArr = {(((th3) this.c).e.getImageView().getMeasuredWidth() / 2) + r6, le9.w(3.0f, ((th3) this.c).e.getImageView().getMeasuredHeight() / 2, r6)};
                        ((th3) this.c).e.getImageView().getLocationInWindow(iArr);
                        int i = iArr[0];
                        int i2 = iArr[1];
                        v18.e().k(v18.y4, O0, Boolean.FALSE, iArr, -1, Boolean.valueOf(z), ((th3) this.c).e.getImageView(), ((th3) this.c).e, new xy2((Object) this, this.b, (byte) 27));
                        break;
                    }
                    str = string;
                    boolean o2 = j6c.I.o();
                    boolean z2 = !o2;
                    if (o2) {
                    }
                    bi9 bi9Var2 = ((th3) this.c).d;
                    bi9Var2.L(o2 ? bi9Var2.e[0] - 1 : 0);
                    ((th3) this.c).e.getImageView().d();
                    int[] iArr2 = {(((th3) this.c).e.getImageView().getMeasuredWidth() / 2) + i, le9.w(3.0f, ((th3) this.c).e.getImageView().getMeasuredHeight() / 2, i2)};
                    ((th3) this.c).e.getImageView().getLocationInWindow(iArr2);
                    int i3 = iArr2[0];
                    int i22 = iArr2[1];
                    v18.e().k(v18.y4, O0, Boolean.FALSE, iArr2, -1, Boolean.valueOf(z2), ((th3) this.c).e.getImageView(), ((th3) this.c).e, new xy2((Object) this, this.b, (byte) 27));
                }
                break;
            case 1:
                i77 i77Var = (i77) this.c;
                k77 k77Var = i77Var.z.r;
                h87 h87Var = (h87) this.b;
                k77Var.H = h87Var;
                h87Var.l();
                i77Var.w.setVisibility(4);
                i77Var.x.setVisibility(0);
                break;
            case 2:
                dgc dgcVar = (dgc) this.c;
                Window.Callback callback = dgcVar.k;
                if (callback != null && dgcVar.l) {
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

    public /* synthetic */ rh3(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public rh3(Context context, Intent intent) {
        this.a = (byte) 3;
        this.b = context;
        this.c = intent;
    }
}
