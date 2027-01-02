// default package

import java.io.Serializable;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class qr6 implements RequestDelegate {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ xze b;
    public final /* synthetic */ long c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ yze e;
    public final /* synthetic */ Runnable f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Cloneable h;
    public final /* synthetic */ Serializable i;

    public /* synthetic */ qr6(ut6 ut6Var, xze xzeVar, long j, xj6 xj6Var, boolean z, yze yzeVar, AtomicInteger atomicInteger, Runnable runnable) {
        this.g = ut6Var;
        this.b = xzeVar;
        this.c = j;
        this.h = xj6Var;
        this.d = z;
        this.e = yzeVar;
        this.i = atomicInteger;
        this.f = runnable;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, bvb bvbVar) {
        char c;
        byte b = this.a;
        Runnable runnable = this.f;
        Object obj = this.i;
        yze yzeVar = this.e;
        boolean z = this.d;
        Cloneable cloneable = this.h;
        xze xzeVar = this.b;
        Object obj2 = this.g;
        switch (b) {
            case 0:
                ut6 ut6Var = (ut6) obj2;
                xj6 xj6Var = (xj6) cloneable;
                AtomicInteger atomicInteger = (AtomicInteger) obj;
                yze.a(xzeVar);
                if (bvbVar == null) {
                    und undVar = (und) tLObject;
                    int i = 0;
                    while (true) {
                        int size = undVar.messages.size();
                        ArrayList<a9c> arrayList = undVar.messages;
                        long j = this.c;
                        if (i < size) {
                            a9c a9cVar = arrayList.get(i);
                            if (a9cVar.dialog_id == 0) {
                                a9cVar.dialog_id = j;
                            }
                            i++;
                        } else {
                            uo5.T(arrayList);
                            ut6Var.o(undVar.messages, xj6Var, undVar.users, undVar.chats, j, false);
                            ut6Var.getMessagesStorage().s1(undVar.users, undVar.chats, true, true);
                            ut6Var.Y1(xj6Var, undVar.messages, z);
                        }
                    }
                } else {
                    yze.c(yzeVar, "messages.getMessages error: " + bvbVar.code + " " + bvbVar.text);
                }
                if (atomicInteger.decrementAndGet() == 0 && runnable != null) {
                    pm.h3(runnable);
                    break;
                }
                break;
            default:
                z3b z3bVar = (z3b) obj2;
                ArrayList arrayList2 = (ArrayList) cloneable;
                int[] iArr = (int[]) obj;
                int i2 = z3bVar.a;
                yze.a(xzeVar);
                if (tLObject != null) {
                    ntd ntdVar = (ntd) tLObject;
                    for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                        n57 n57Var = (n57) arrayList2.get(i3);
                        int i4 = 0;
                        while (true) {
                            int size2 = ntdVar.stories.size();
                            long j2 = this.c;
                            if (i4 >= size2) {
                                l0d l0dVar = new l0d();
                                l0dVar.id = z3b.d(n57Var);
                                z3b.a(i2, j2, n57Var, l0dVar);
                            } else if (ntdVar.stories.get(i4).id == z3b.d(n57Var)) {
                                z3b.a(i2, j2, n57Var, ntdVar.stories.get(i4));
                            } else {
                                i4++;
                            }
                        }
                        if (z) {
                            z3bVar.b.a.b(new l3b(z3bVar, arrayList2, (byte) 3));
                        }
                    }
                    c = 0;
                } else {
                    c = 0;
                    if (bvbVar != null) {
                        yze.c(yzeVar, "fillMessagesWithStories: getStoriesByID error " + bvbVar.code + " " + bvbVar.text);
                    }
                }
                int i5 = iArr[c] - 1;
                iArr[c] = i5;
                if (i5 == 0) {
                    runnable.run();
                    break;
                }
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ qr6(z3b z3bVar, xze xzeVar, ArrayList arrayList, long j, boolean z, yze yzeVar, int[] iArr, Runnable runnable) {
        this.g = z3bVar;
        this.b = xzeVar;
        this.h = arrayList;
        this.c = j;
        this.d = z;
        this.e = yzeVar;
        this.i = iArr;
        this.f = runnable;
    }
}
