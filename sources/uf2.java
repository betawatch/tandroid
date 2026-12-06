// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.WallpapersListActivity;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class uf2 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jg2 b;

    public /* synthetic */ uf2(jg2 jg2Var, byte b) {
        this.a = b;
        this.b = jg2Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        byte b2 = 1;
        jg2 jg2Var = this.b;
        switch (b) {
            case 0:
                b32 b32Var = jg2Var.N1;
                p22 p22Var = b32Var.H1;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = b32Var.p1;
                ao aoVar = jg2Var.P1;
                if (p22Var != chatAttachAlertPhotoLayout) {
                    aoVar.setText(fg6.M0(2131745210, null));
                    b32 b32Var2 = jg2Var.N1;
                    b32Var2.d1(b32Var2.p1);
                    break;
                } else {
                    aoVar.setText(fg6.M0(2131752096, null));
                    b32 b32Var3 = jg2Var.N1;
                    if (b32Var3.x1 == null) {
                        p22[] p22VarArr = b32Var3.F1;
                        Context context = b32Var3.getContext();
                        nvb nvbVar = b32Var3.a;
                        z32 z32Var = new z32(b32Var3, nvbVar, context);
                        z32Var.K = ul.M(80.0f);
                        z32Var.N = (byte) 3;
                        xu xuVar = new xu(z32Var, context, nvbVar, (byte) 7);
                        z32Var.J = xuVar;
                        pz0 pz0Var = new pz0(z32Var, context);
                        z32Var.M = pz0Var;
                        xuVar.setAdapter(pz0Var);
                        xuVar.setClipToPadding(false);
                        xuVar.setItemAnimator(null);
                        xuVar.setLayoutAnimation(null);
                        xuVar.setVerticalScrollBarEnabled(false);
                        qwb.l(xuVar, 21, svb.A5, nvbVar);
                        z32Var.addView(xuVar, n0f.c(-1.0f, -1));
                        z32Var.a(xuVar);
                        xuVar.setOnScrollListener(new y(z32Var, (byte) 18));
                        ds0 ds0Var = new ds0(z32Var, z32Var.K, b2);
                        z32Var.L = ds0Var;
                        ds0Var.O = new gs1(z32Var, b2);
                        xuVar.setLayoutManager(ds0Var);
                        b32Var3.x1 = z32Var;
                        p22VarArr[13] = z32Var;
                        z32Var.setDelegate(new yw(b32Var3, (byte) 4));
                    }
                    b32Var3.d1(b32Var3.x1);
                    z32 z32Var2 = jg2Var.N1.x1;
                    boolean z = jg2Var.C1;
                    pz0 pz0Var2 = z32Var2.M;
                    ((ArrayList) pz0Var2.e).clear();
                    WallpapersListActivity.A0((ArrayList) pz0Var2.e, z);
                    pz0Var2.f();
                    break;
                }
            case 1:
                if (!jg2Var.E0()) {
                    jg2Var.dismiss();
                    break;
                } else {
                    jg2Var.I0(true);
                    jg2Var.P0(true);
                    break;
                }
            case 2:
                if (jg2Var.I1 == null) {
                    jg2Var.K0(!jg2Var.C1);
                    break;
                }
                break;
            default:
                jg2Var.z0(false);
                break;
        }
    }
}
