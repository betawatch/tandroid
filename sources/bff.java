// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public abstract class bff {
    public void a(mdf mdfVar, mdf mdfVar2) {
        mdfVar.b = mdfVar2;
    }

    public void b(mdf mdfVar, Thread thread) {
        mdfVar.a = thread;
    }

    public boolean c(mif mifVar, tpe tpeVar, tpe tpeVar2) {
        synchronized (mifVar) {
            if (mifVar.b != tpeVar) {
                return false;
            }
            mifVar.b = tpeVar2;
            return true;
        }
    }

    public boolean d(mif mifVar, Object obj, Object obj2) {
        synchronized (mifVar) {
            if (mifVar.a != obj) {
                return false;
            }
            mifVar.a = obj2;
            return true;
        }
    }

    public boolean e(mif mifVar, mdf mdfVar, mdf mdfVar2) {
        synchronized (mifVar) {
            if (mifVar.c != mdfVar) {
                return false;
            }
            mifVar.c = mdfVar2;
            return true;
        }
    }
}
