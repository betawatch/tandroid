// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public abstract class jff {
    public void a(udf udfVar, udf udfVar2) {
        udfVar.b = udfVar2;
    }

    public void b(udf udfVar, Thread thread) {
        udfVar.a = thread;
    }

    public boolean c(uif uifVar, bqe bqeVar, bqe bqeVar2) {
        synchronized (uifVar) {
            if (uifVar.b != bqeVar) {
                return false;
            }
            uifVar.b = bqeVar2;
            return true;
        }
    }

    public boolean d(uif uifVar, Object obj, Object obj2) {
        synchronized (uifVar) {
            if (uifVar.a != obj) {
                return false;
            }
            uifVar.a = obj2;
            return true;
        }
    }

    public boolean e(uif uifVar, udf udfVar, udf udfVar2) {
        synchronized (uifVar) {
            if (uifVar.c != udfVar) {
                return false;
            }
            uifVar.c = udfVar2;
            return true;
        }
    }
}
