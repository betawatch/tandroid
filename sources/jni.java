// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class jni {
    public noi a(toi toiVar) {
        noi noiVar;
        noi noiVar2 = noi.d;
        synchronized (toiVar) {
            noiVar = toiVar.b;
            if (noiVar != noiVar2) {
                toiVar.b = noiVar2;
            }
        }
        return noiVar;
    }

    public roi b(toi toiVar) {
        roi roiVar;
        roi roiVar2 = roi.c;
        synchronized (toiVar) {
            roiVar = toiVar.c;
            if (roiVar != roiVar2) {
                toiVar.c = roiVar2;
            }
        }
        return roiVar;
    }

    public void c(roi roiVar, roi roiVar2) {
        roiVar.b = roiVar2;
    }

    public void d(roi roiVar, Thread thread) {
        roiVar.a = thread;
    }

    public boolean e(toi toiVar, noi noiVar, noi noiVar2) {
        synchronized (toiVar) {
            if (toiVar.b != noiVar) {
                return false;
            }
            toiVar.b = noiVar2;
            return true;
        }
    }

    public boolean f(toi toiVar, Object obj, Object obj2) {
        synchronized (toiVar) {
            if (toiVar.a != obj) {
                return false;
            }
            toiVar.a = obj2;
            return true;
        }
    }

    public boolean g(toi toiVar, roi roiVar, roi roiVar2) {
        synchronized (toiVar) {
            if (toiVar.c != roiVar) {
                return false;
            }
            toiVar.c = roiVar2;
            return true;
        }
    }
}
