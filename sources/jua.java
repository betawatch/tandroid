// default package

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
