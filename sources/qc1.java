// default package

import java.io.Serializable;
import java.lang.annotation.Annotation;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public abstract class qc1 implements w96, Serializable {
    public static final Object NO_RECEIVER = pc1.a;
    private final boolean isTopLevel;
    private final String name;
    private final Class owner;
    protected final Object receiver;
    private transient w96 reflected;
    private final String signature;

    public qc1(Object obj, Class cls, String str, String str2, boolean z) {
        this.receiver = obj;
        this.owner = cls;
        this.name = str;
        this.signature = str2;
        this.isTopLevel = z;
    }

    @Override // w96
    public Object call(Object... objArr) {
        return getReflected().call(objArr);
    }

    @Override // w96
    public Object callBy(Map map) {
        return getReflected().callBy(map);
    }

    public w96 compute() {
        w96 w96Var = this.reflected;
        if (w96Var != null) {
            return w96Var;
        }
        w96 computeReflected = computeReflected();
        this.reflected = computeReflected;
        return computeReflected;
    }

    public w96 computeReflected() {
        cq9.a.getClass();
        return this;
    }

    @Override // v96
    public List<Annotation> getAnnotations() {
        return getReflected().getAnnotations();
    }

    public Object getBoundReceiver() {
        return this.receiver;
    }

    public String getName() {
        return this.name;
    }

    public x96 getOwner() {
        Class cls = this.owner;
        if (cls == null) {
            return null;
        }
        if (!this.isTopLevel) {
            return cq9.a(cls);
        }
        cq9.a.getClass();
        return new db8(cls);
    }

    @Override // w96
    public List<Object> getParameters() {
        return getReflected().getParameters();
    }

    public abstract w96 getReflected();

    @Override // w96
    public ba6 getReturnType() {
        getReflected().getReturnType();
        return null;
    }

    public String getSignature() {
        return this.signature;
    }

    @Override // w96
    public List<Object> getTypeParameters() {
        return getReflected().getTypeParameters();
    }

    @Override // w96
    public ca6 getVisibility() {
        return getReflected().getVisibility();
    }

    @Override // w96
    public boolean isAbstract() {
        return getReflected().isAbstract();
    }

    @Override // w96
    public boolean isFinal() {
        return getReflected().isFinal();
    }

    @Override // w96
    public boolean isOpen() {
        return getReflected().isOpen();
    }
}
