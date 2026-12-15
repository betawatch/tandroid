// default package

import java.io.Serializable;
import java.lang.annotation.Annotation;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public abstract class gb1 implements q36, Serializable {
    public static final Object NO_RECEIVER = fb1.a;
    private final boolean isTopLevel;
    private final String name;
    private final Class owner;
    protected final Object receiver;
    private transient q36 reflected;
    private final String signature;

    public gb1(Object obj, Class cls, String str, String str2, boolean z) {
        this.receiver = obj;
        this.owner = cls;
        this.name = str;
        this.signature = str2;
        this.isTopLevel = z;
    }

    @Override // q36
    public Object call(Object... objArr) {
        return getReflected().call(objArr);
    }

    @Override // q36
    public Object callBy(Map map) {
        return getReflected().callBy(map);
    }

    public q36 compute() {
        q36 q36Var = this.reflected;
        if (q36Var != null) {
            return q36Var;
        }
        q36 computeReflected = computeReflected();
        this.reflected = computeReflected;
        return computeReflected;
    }

    public q36 computeReflected() {
        sh9.a.getClass();
        return this;
    }

    @Override // p36
    public List<Annotation> getAnnotations() {
        return getReflected().getAnnotations();
    }

    public Object getBoundReceiver() {
        return this.receiver;
    }

    public String getName() {
        return this.name;
    }

    public r36 getOwner() {
        Class cls = this.owner;
        if (cls == null) {
            return null;
        }
        if (!this.isTopLevel) {
            return sh9.a(cls);
        }
        sh9.a.getClass();
        return new c38(cls);
    }

    @Override // q36
    public List<Object> getParameters() {
        return getReflected().getParameters();
    }

    public abstract q36 getReflected();

    @Override // q36
    public v36 getReturnType() {
        getReflected().getReturnType();
        return null;
    }

    public String getSignature() {
        return this.signature;
    }

    @Override // q36
    public List<Object> getTypeParameters() {
        return getReflected().getTypeParameters();
    }

    @Override // q36
    public w36 getVisibility() {
        return getReflected().getVisibility();
    }

    @Override // q36
    public boolean isAbstract() {
        return getReflected().isAbstract();
    }

    @Override // q36
    public boolean isFinal() {
        return getReflected().isFinal();
    }

    @Override // q36
    public boolean isOpen() {
        return getReflected().isOpen();
    }
}
