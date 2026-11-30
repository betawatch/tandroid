// default package

import java.io.Serializable;
import java.lang.annotation.Annotation;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public abstract class u91 implements ey5, Serializable {
    public static final Object NO_RECEIVER = t91.a;
    private final boolean isTopLevel;
    private final String name;
    private final Class owner;
    protected final Object receiver;
    private transient ey5 reflected;
    private final String signature;

    public u91(Object obj, Class cls, String str, String str2, boolean z) {
        this.receiver = obj;
        this.owner = cls;
        this.name = str;
        this.signature = str2;
        this.isTopLevel = z;
    }

    @Override // ey5
    public Object call(Object... objArr) {
        return getReflected().call(objArr);
    }

    @Override // ey5
    public Object callBy(Map map) {
        return getReflected().callBy(map);
    }

    public ey5 compute() {
        ey5 ey5Var = this.reflected;
        if (ey5Var != null) {
            return ey5Var;
        }
        ey5 computeReflected = computeReflected();
        this.reflected = computeReflected;
        return computeReflected;
    }

    public ey5 computeReflected() {
        ab9.a.getClass();
        return this;
    }

    @Override // dy5
    public List<Annotation> getAnnotations() {
        return getReflected().getAnnotations();
    }

    public Object getBoundReceiver() {
        return this.receiver;
    }

    public String getName() {
        return this.name;
    }

    public fy5 getOwner() {
        Class cls = this.owner;
        if (cls == null) {
            return null;
        }
        if (!this.isTopLevel) {
            return ab9.a(cls);
        }
        ab9.a.getClass();
        return new lw7(cls);
    }

    @Override // ey5
    public List<Object> getParameters() {
        return getReflected().getParameters();
    }

    public abstract ey5 getReflected();

    @Override // ey5
    public jy5 getReturnType() {
        getReflected().getReturnType();
        return null;
    }

    public String getSignature() {
        return this.signature;
    }

    @Override // ey5
    public List<Object> getTypeParameters() {
        return getReflected().getTypeParameters();
    }

    @Override // ey5
    public ky5 getVisibility() {
        return getReflected().getVisibility();
    }

    @Override // ey5
    public boolean isAbstract() {
        return getReflected().isAbstract();
    }

    @Override // ey5
    public boolean isFinal() {
        return getReflected().isFinal();
    }

    @Override // ey5
    public boolean isOpen() {
        return getReflected().isOpen();
    }
}
