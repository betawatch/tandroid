// default package

import java.io.Serializable;
import java.lang.annotation.Annotation;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public abstract class gb1 implements p36, Serializable {
    public static final Object NO_RECEIVER = fb1.a;
    private final boolean isTopLevel;
    private final String name;
    private final Class owner;
    protected final Object receiver;
    private transient p36 reflected;
    private final String signature;

    public gb1(Object obj, Class cls, String str, String str2, boolean z) {
        this.receiver = obj;
        this.owner = cls;
        this.name = str;
        this.signature = str2;
        this.isTopLevel = z;
    }

    @Override // p36
    public Object call(Object... objArr) {
        return getReflected().call(objArr);
    }

    @Override // p36
    public Object callBy(Map map) {
        return getReflected().callBy(map);
    }

    public p36 compute() {
        p36 p36Var = this.reflected;
        if (p36Var != null) {
            return p36Var;
        }
        p36 computeReflected = computeReflected();
        this.reflected = computeReflected;
        return computeReflected;
    }

    public p36 computeReflected() {
        rh9.a.getClass();
        return this;
    }

    @Override // o36
    public List<Annotation> getAnnotations() {
        return getReflected().getAnnotations();
    }

    public Object getBoundReceiver() {
        return this.receiver;
    }

    public String getName() {
        return this.name;
    }

    public q36 getOwner() {
        Class cls = this.owner;
        if (cls == null) {
            return null;
        }
        if (!this.isTopLevel) {
            return rh9.a(cls);
        }
        rh9.a.getClass();
        return new b38(cls);
    }

    @Override // p36
    public List<Object> getParameters() {
        return getReflected().getParameters();
    }

    public abstract p36 getReflected();

    @Override // p36
    public u36 getReturnType() {
        getReflected().getReturnType();
        return null;
    }

    public String getSignature() {
        return this.signature;
    }

    @Override // p36
    public List<Object> getTypeParameters() {
        return getReflected().getTypeParameters();
    }

    @Override // p36
    public v36 getVisibility() {
        return getReflected().getVisibility();
    }

    @Override // p36
    public boolean isAbstract() {
        return getReflected().isAbstract();
    }

    @Override // p36
    public boolean isFinal() {
        return getReflected().isFinal();
    }

    @Override // p36
    public boolean isOpen() {
        return getReflected().isOpen();
    }
}
