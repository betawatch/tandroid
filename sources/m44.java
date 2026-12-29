// default package

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.regex.Pattern;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class m44 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ n44 b;

    public /* synthetic */ m44(n44 n44Var, byte b) {
        this.a = b;
        this.b = n44Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        TLRPC.StickerSet stickerSet;
        TLRPC.StickerSet stickerSet2;
        Integer num;
        View view2;
        int U;
        int i;
        TLRPC.StickerSet stickerSet3;
        byte b = this.a;
        n44 n44Var = this.b;
        switch (b) {
            case 0:
                j44 j44Var = n44Var.x;
                if (j44Var != null && (stickerSet = j44Var.b) != null) {
                    u54 u54Var = n44Var.K;
                    if (!u54Var.y2) {
                        u54Var.y2 = true;
                        ArrayList arrayList = new ArrayList(1);
                        wac wacVar = new wac();
                        wacVar.id = stickerSet.id;
                        wacVar.access_hash = stickerSet.access_hash;
                        arrayList.add(wacVar);
                        new u34(u54Var, u54Var.c2, u54Var.getContext(), u54Var.d2, arrayList, stickerSet).show();
                        break;
                    }
                }
                break;
            case 1:
                uu8 uu8Var = n44Var.r;
                TextView textView = n44Var.n;
                TextView textView2 = n44Var.h;
                if (textView2 == null || textView2.getVisibility() != 0 || !textView2.isEnabled()) {
                    if (textView == null || textView.getVisibility() != 0 || !textView.isEnabled()) {
                        if (uu8Var != null && uu8Var.getVisibility() == 0 && uu8Var.y.isEnabled()) {
                            uu8Var.performClick();
                            break;
                        }
                    } else {
                        textView.performClick();
                        break;
                    }
                } else {
                    textView2.performClick();
                    break;
                }
                break;
            case 2:
                u54 u54Var2 = n44Var.K;
                ArrayList arrayList2 = u54Var2.t1;
                j44 j44Var2 = n44Var.x;
                if (j44Var2 != null && (stickerSet2 = j44Var2.b) != null) {
                    j44Var2.f = true;
                    g44 g44Var = u54Var2.V;
                    int i2 = u54Var2.g1;
                    ArrayList arrayList3 = u54Var2.u1;
                    i44 i44Var = u54Var2.T;
                    if (!arrayList2.contains(Long.valueOf(stickerSet2.id))) {
                        arrayList2.add(Long.valueOf(n44Var.x.b.id));
                    }
                    n44Var.a(true);
                    int i3 = 0;
                    while (true) {
                        if (i3 >= i44Var.getChildCount()) {
                            num = null;
                            view2 = null;
                        } else if (!(i44Var.getChildAt(i3) instanceof l44) || (U = RecyclerView.U((view2 = i44Var.getChildAt(i3)))) < 0 || (i = g44Var.x.get(U)) < 0 || i >= arrayList3.size() || arrayList3.get(i) == null || n44Var.x == null || ((j44) arrayList3.get(i)).b.id != n44Var.x.b.id) {
                            i3++;
                        } else {
                            num = Integer.valueOf(U);
                        }
                    }
                    if (num != null) {
                        g44Var.E(num.intValue(), view2);
                    }
                    if (n44Var.s == null) {
                        wac wacVar2 = new wac();
                        TLRPC.StickerSet stickerSet4 = n44Var.x.b;
                        wacVar2.id = stickerSet4.id;
                        wacVar2.access_hash = stickerSet4.access_hash;
                        TLRPC.TL_messages_stickerSet o0 = zz6.e0(i2).o0(wacVar2, true);
                        if (o0 != null && o0.set != null) {
                            e eVar = u54Var2.c2;
                            if (eVar == null) {
                                eVar = new hw0(n44Var, (byte) 5);
                            }
                            f24.A0(eVar, o0, true, null, new xy3(n44Var, (byte) 12));
                            break;
                        } else {
                            ex7.f(i2).b(n44Var, 67);
                            zz6 e0 = zz6.e0(i2);
                            n44Var.s = wacVar2;
                            e0.o0(wacVar2, false);
                            break;
                        }
                    }
                }
                break;
            case 3:
                u54 u54Var3 = n44Var.K;
                j44 j44Var3 = n44Var.x;
                if (j44Var3 != null && (stickerSet3 = j44Var3.b) != null) {
                    j44Var3.f = false;
                    ArrayList arrayList4 = u54Var3.t1;
                    int i4 = u54Var3.g1;
                    arrayList4.remove(Long.valueOf(stickerSet3.id));
                    n44Var.a(true);
                    b44 b44Var = u54Var3.M;
                    if (b44Var != null) {
                        b44Var.p(u54Var3.getEmojipacks());
                    }
                    u54Var3.U(u54Var3.U.H0());
                    if (n44Var.w == null) {
                        wac wacVar3 = new wac();
                        TLRPC.StickerSet stickerSet5 = n44Var.x.b;
                        wacVar3.id = stickerSet5.id;
                        wacVar3.access_hash = stickerSet5.access_hash;
                        TLRPC.TL_messages_stickerSet o02 = zz6.e0(i4).o0(wacVar3, true);
                        if (o02 != null && o02.set != null) {
                            e eVar2 = u54Var3.c2;
                            if (eVar2 == null) {
                                eVar2 = new hw0(n44Var, (byte) 5);
                            }
                            e eVar3 = eVar2;
                            c04 c04Var = new c04(n44Var, o02, (byte) 4);
                            Pattern pattern = f24.O1;
                            if (eVar3.getFragmentView() != null) {
                                zz6.e0(eVar3.getCurrentAccount()).k2(eVar3.getFragmentView().getContext(), o02, null, 0, eVar3, null, true, true, c04Var, false);
                                break;
                            }
                        } else {
                            ex7.f(i4).b(n44Var, 67);
                            zz6 e02 = zz6.e0(i4);
                            n44Var.w = wacVar3;
                            e02.o0(wacVar3, false);
                            break;
                        }
                    }
                }
                break;
            case 4:
                w44 w44Var = n44Var.K.x1;
                if (w44Var != null) {
                    w44Var.p();
                    break;
                }
                break;
            case 5:
                w44 w44Var2 = n44Var.K.x1;
                if (w44Var2 != null) {
                    w44Var2.p();
                    break;
                }
                break;
            default:
                w44 w44Var3 = n44Var.K.x1;
                if (w44Var3 != null) {
                    w44Var3.p();
                    break;
                }
                break;
        }
    }
}
