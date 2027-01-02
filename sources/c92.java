// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class c92 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ m92 b;

    public /* synthetic */ c92(m92 m92Var, byte b) {
        this.a = b;
        this.b = m92Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, bvb bvbVar) {
        byte b = this.a;
        final m92 m92Var = this.b;
        switch (b) {
            case 0:
                if (dja.b(xfb.b, tLObject)) {
                    pm.h3(new d92(m92Var, (byte) 3));
                    break;
                }
                break;
            case 1:
                final byte b2 = 0;
                pm.h3(new Runnable() { // from class: f92
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLObject tLObject2 = tLObject;
                        m92 m92Var2 = m92Var;
                        byte b4 = 0;
                        switch (b3) {
                            case 0:
                                ArrayList arrayList = m92Var2.j0;
                                m92Var2.h0 = false;
                                if (tLObject2 != null && m92Var2.getParentActivity() != null) {
                                    for (int i = 0; i < arrayList.size(); i++) {
                                        m92Var2.n.removeView((View) arrayList.get(i));
                                    }
                                    arrayList.clear();
                                    amd amdVar = (amd) tLObject2;
                                    for (int i2 = 0; i2 < amdVar.chats.size(); i2++) {
                                        nb nbVar = new nb(m92Var2.getParentActivity(), new g92(m92Var2, b4), false, 0);
                                        jlb jlbVar = amdVar.chats.get(i2);
                                        boolean z = true;
                                        if (i2 != amdVar.chats.size() - 1) {
                                            z = false;
                                        }
                                        nbVar.a(z, jlbVar);
                                        arrayList.add(nbVar);
                                        m92Var2.y.addView(nbVar, f2i.o(-1, 72));
                                    }
                                    m92Var2.p0();
                                    break;
                                }
                                break;
                            default:
                                if (dja.b(xfb.b, tLObject2)) {
                                    for (int i3 = 0; i3 < m92Var2.b0.usernames.size(); i3++) {
                                        wad wadVar = m92Var2.b0.usernames.get(i3);
                                        if (wadVar != null && wadVar.active && !wadVar.editable) {
                                            wadVar.active = false;
                                        }
                                    }
                                }
                                m92Var2.x0 = false;
                                pm.h3(new d92(m92Var2, (byte) 4));
                                break;
                        }
                    }
                });
                break;
            case 2:
                final byte b3 = 1;
                pm.h3(new Runnable() { // from class: f92
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TLObject tLObject2 = tLObject;
                        m92 m92Var2 = m92Var;
                        byte b4 = 0;
                        switch (b32) {
                            case 0:
                                ArrayList arrayList = m92Var2.j0;
                                m92Var2.h0 = false;
                                if (tLObject2 != null && m92Var2.getParentActivity() != null) {
                                    for (int i = 0; i < arrayList.size(); i++) {
                                        m92Var2.n.removeView((View) arrayList.get(i));
                                    }
                                    arrayList.clear();
                                    amd amdVar = (amd) tLObject2;
                                    for (int i2 = 0; i2 < amdVar.chats.size(); i2++) {
                                        nb nbVar = new nb(m92Var2.getParentActivity(), new g92(m92Var2, b4), false, 0);
                                        jlb jlbVar = amdVar.chats.get(i2);
                                        boolean z = true;
                                        if (i2 != amdVar.chats.size() - 1) {
                                            z = false;
                                        }
                                        nbVar.a(z, jlbVar);
                                        arrayList.add(nbVar);
                                        m92Var2.y.addView(nbVar, f2i.o(-1, 72));
                                    }
                                    m92Var2.p0();
                                    break;
                                }
                                break;
                            default:
                                if (dja.b(xfb.b, tLObject2)) {
                                    for (int i3 = 0; i3 < m92Var2.b0.usernames.size(); i3++) {
                                        wad wadVar = m92Var2.b0.usernames.get(i3);
                                        if (wadVar != null && wadVar.active && !wadVar.editable) {
                                            wadVar.active = false;
                                        }
                                    }
                                }
                                m92Var2.x0 = false;
                                pm.h3(new d92(m92Var2, (byte) 4));
                                break;
                        }
                    }
                });
                break;
            default:
                pm.h3(new nx1(m92Var, bvbVar, (byte) 26));
                break;
        }
    }
}
