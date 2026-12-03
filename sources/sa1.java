// default package

import java.io.Serializable;
import java.lang.annotation.Annotation;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public abstract class sa1 implements y06, Serializable {
    public static final Object NO_RECEIVER = ra1.a;
    private final boolean isTopLevel;
    private final String name;
    private final Class owner;
    protected final Object receiver;
    private transient y06 reflected;
    private final String signature;

    public sa1(Object obj, Class cls, String str, String str2, boolean z) {
        this.receiver = obj;
        this.owner = cls;
        this.name = str;
        this.signature = str2;
        this.isTopLevel = z;
    }

    @Override // y06
    public Object call(Object... objArr) {
        return getReflected().call(objArr);
    }

    @Override // y06
    public Object callBy(Map map) {
        return getReflected().callBy(map);
    }

    public y06 compute() {
        y06 y06Var = this.reflected;
        if (y06Var != null) {
            return y06Var;
        }
        y06 computeReflected = computeReflected();
        this.reflected = computeReflected;
        return computeReflected;
    }

    public y06 computeReflected() {
        be9.a.getClass();
        return this;
    }

    @Override // x06
    public List<Annotation> getAnnotations() {
        return getReflected().getAnnotations();
    }

    public Object getBoundReceiver() {
        return this.receiver;
    }

    public String getName() {
        return this.name;
    }

    public z06 getOwner() {
        Class cls = this.owner;
        if (cls == null) {
            return null;
        }
        if (!this.isTopLevel) {
            return be9.a(cls);
        }
        be9.a.getClass();
        return new mz7(cls);
    }

    @Override // y06
    public List<Object> getParameters() {
        return getReflected().getParameters();
    }

    public abstract y06 getReflected();

    @Override // y06
    public d16 getReturnType() {
        getReflected().getReturnType();
        return null;
    }

    public String getSignature() {
        return this.signature;
    }

    @Override // y06
    public List<Object> getTypeParameters() {
        return getReflected().getTypeParameters();
    }

    @Override // y06
    public e16 getVisibility() {
        return getReflected().getVisibility();
    }

    @Override // y06
    public boolean isAbstract() {
        return getReflected().isAbstract();
    }

    @Override // y06
    public boolean isFinal() {
        return getReflected().isFinal();
    }

    @Override // y06
    public boolean isOpen() {
        return getReflected().isOpen();
    }
}
