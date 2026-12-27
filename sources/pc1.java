// default package

import java.io.Serializable;
import java.lang.annotation.Annotation;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class pc1 implements u96, Serializable {
    public static final Object NO_RECEIVER = oc1.a;
    private final boolean isTopLevel;
    private final String name;
    private final Class owner;
    protected final Object receiver;
    private transient u96 reflected;
    private final String signature;

    public pc1(Object obj, Class cls, String str, String str2, boolean z) {
        this.receiver = obj;
        this.owner = cls;
        this.name = str;
        this.signature = str2;
        this.isTopLevel = z;
    }

    @Override // u96
    public Object call(Object... objArr) {
        return getReflected().call(objArr);
    }

    @Override // u96
    public Object callBy(Map map) {
        return getReflected().callBy(map);
    }

    public u96 compute() {
        u96 u96Var = this.reflected;
        if (u96Var != null) {
            return u96Var;
        }
        u96 computeReflected = computeReflected();
        this.reflected = computeReflected;
        return computeReflected;
    }

    public u96 computeReflected() {
        dp9.a.getClass();
        return this;
    }

    @Override // t96
    public List<Annotation> getAnnotations() {
        return getReflected().getAnnotations();
    }

    public Object getBoundReceiver() {
        return this.receiver;
    }

    public String getName() {
        return this.name;
    }

    public v96 getOwner() {
        Class cls = this.owner;
        if (cls == null) {
            return null;
        }
        if (!this.isTopLevel) {
            return dp9.a(cls);
        }
        dp9.a.getClass();
        return new da8(cls);
    }

    @Override // u96
    public List<Object> getParameters() {
        return getReflected().getParameters();
    }

    public abstract u96 getReflected();

    @Override // u96
    public z96 getReturnType() {
        getReflected().getReturnType();
        return null;
    }

    public String getSignature() {
        return this.signature;
    }

    @Override // u96
    public List<Object> getTypeParameters() {
        return getReflected().getTypeParameters();
    }

    @Override // u96
    public aa6 getVisibility() {
        return getReflected().getVisibility();
    }

    @Override // u96
    public boolean isAbstract() {
        return getReflected().isAbstract();
    }

    @Override // u96
    public boolean isFinal() {
        return getReflected().isFinal();
    }

    @Override // u96
    public boolean isOpen() {
        return getReflected().isOpen();
    }
}
