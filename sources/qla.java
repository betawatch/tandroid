// default package

import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class qla extends gsf {
    public final /* synthetic */ rla h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qla(rla rlaVar, t8b t8bVar, long j, int i) {
        super(i, j, t8bVar);
        this.h = rlaVar;
    }

    @Override // gsf
    public final void a(ArrayList arrayList) {
        yja yjaVar;
        z77 messageObject;
        rla rlaVar = this.h;
        tla tlaVar = rlaVar.J;
        int i = 0;
        while (true) {
            wka[] wkaVarArr = tlaVar.b0;
            if (i >= wkaVarArr.length) {
                yjaVar = null;
                break;
            }
            yja yjaVar2 = wkaVarArr[i].h;
            if (yjaVar2 != null && yjaVar2.getAdapter() == rlaVar) {
                yjaVar = tlaVar.b0[i].h;
                break;
            }
            i++;
        }
        if (yjaVar != null) {
            for (int i2 = 0; i2 < yjaVar.getChildCount(); i2++) {
                View childAt = yjaVar.getChildAt(i2);
                if ((childAt instanceof wla) && (messageObject = ((wla) childAt).getMessageObject()) != null && messageObject.K4()) {
                    arrayList.add(Integer.valueOf(messageObject.l.id));
                }
            }
        }
    }

    @Override // gsf
    public final boolean d(ArrayList arrayList, ktd ktdVar) {
        e0d e0dVar;
        l8b l8bVar = this.h.s;
        ArrayList<x0d> arrayList2 = ktdVar.views;
        l8bVar.getClass();
        if (arrayList != null && arrayList2 != null) {
            boolean z = false;
            for (int i = 0; i < arrayList.size(); i++) {
                Integer num = (Integer) arrayList.get(i);
                num.getClass();
                if (i >= arrayList2.size()) {
                    break;
                }
                x0d x0dVar = arrayList2.get(i);
                z77 z77Var = (z77) l8bVar.j.get(num);
                if (z77Var != null && (e0dVar = z77Var.l) != null) {
                    e0dVar.views = x0dVar;
                    z = true;
                }
            }
            if (z) {
                l8bVar.x();
            }
        }
        return true;
    }
}
