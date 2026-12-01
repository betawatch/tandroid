// default package

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jua implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lua b;

    public /* synthetic */ jua(lua luaVar, byte b) {
        this.a = b;
        this.b = luaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        lua luaVar = this.b;
        switch (b) {
            case 0:
                if (luaVar.j.isEmpty()) {
                    luaVar.i = true;
                    lua.n = null;
                    kua kuaVar = luaVar.f;
                    if (kuaVar != null) {
                        kuaVar.a = false;
                        luaVar.f = null;
                    }
                    luaVar.d.removeView(luaVar.e);
                    if (luaVar.d.getParent() instanceof ViewGroup) {
                        ((ViewGroup) luaVar.d.getParent()).removeView(luaVar.d);
                        break;
                    }
                }
                break;
            default:
                ArrayList arrayList = luaVar.j;
                for (int i = 0; i < arrayList.size(); i++) {
                    ((View) arrayList.get(i)).invalidate();
                }
                break;
        }
    }
}
