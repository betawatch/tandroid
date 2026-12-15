// default package

import java.io.Serializable;
import java.lang.annotation.Annotation;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public abstract class gb1 implements n36, Serializable {
    public static final Object NO_RECEIVER = fb1.a;
    private final boolean isTopLevel;
    private final String name;
    private final Class owner;
    protected final Object receiver;
    private transient n36 reflected;
    private final String signature;

    public gb1(Object obj, Class cls, String str, String str2, boolean z) {
        this.receiver = obj;
        this.owner = cls;
        this.name = str;
        this.signature = str2;
        this.isTopLevel = z;
    }

    @Override // n36
    public Object call(Object... objArr) {
        return getReflected().call(objArr);
    }

    @Override // n36
    public Object callBy(Map map) {
        return getReflected().callBy(map);
    }

    public n36 compute() {
        n36 n36Var = this.reflected;
        if (n36Var != null) {
            return n36Var;
        }
        n36 computeReflected = computeReflected();
        this.reflected = computeReflected;
        return computeReflected;
    }

    public n36 computeReflected() {
        oh9.a.getClass();
        return this;
    }

    @Override // m36
    public List<Annotation> getAnnotations() {
        return getReflected().getAnnotations();
    }

    public Object getBoundReceiver() {
        return this.receiver;
    }

    public String getName() {
        return this.name;
    }

    public o36 getOwner() {
        Class cls = this.owner;
        if (cls == null) {
            return null;
        }
        if (!this.isTopLevel) {
            return oh9.a(cls);
        }
        oh9.a.getClass();
        return new x28(cls);
    }

    @Override // n36
    public List<Object> getParameters() {
        return getReflected().getParameters();
    }

    public abstract n36 getReflected();

    @Override // n36
    public s36 getReturnType() {
        getReflected().getReturnType();
        return null;
    }

    public String getSignature() {
        return this.signature;
    }

    @Override // n36
    public List<Object> getTypeParameters() {
        return getReflected().getTypeParameters();
    }

    @Override // n36
    public t36 getVisibility() {
        return getReflected().getVisibility();
    }

    @Override // n36
    public boolean isAbstract() {
        return getReflected().isAbstract();
    }

    @Override // n36
    public boolean isFinal() {
        return getReflected().isFinal();
    }

    @Override // n36
    public boolean isOpen() {
        return getReflected().isOpen();
    }
}
