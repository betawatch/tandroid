// default package

import java.io.Serializable;
import java.lang.annotation.Annotation;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public abstract class uc1 implements ba6, Serializable {
    public static final Object NO_RECEIVER = tc1.a;
    private final boolean isTopLevel;
    private final String name;
    private final Class owner;
    protected final Object receiver;
    private transient ba6 reflected;
    private final String signature;

    public uc1(Object obj, Class cls, String str, String str2, boolean z) {
        this.receiver = obj;
        this.owner = cls;
        this.name = str;
        this.signature = str2;
        this.isTopLevel = z;
    }

    @Override // ba6
    public Object call(Object... objArr) {
        return getReflected().call(objArr);
    }

    @Override // ba6
    public Object callBy(Map map) {
        return getReflected().callBy(map);
    }

    public ba6 compute() {
        ba6 ba6Var = this.reflected;
        if (ba6Var != null) {
            return ba6Var;
        }
        ba6 computeReflected = computeReflected();
        this.reflected = computeReflected;
        return computeReflected;
    }

    public ba6 computeReflected() {
        ip9.a.getClass();
        return this;
    }

    @Override // aa6
    public List<Annotation> getAnnotations() {
        return getReflected().getAnnotations();
    }

    public Object getBoundReceiver() {
        return this.receiver;
    }

    public String getName() {
        return this.name;
    }

    public ca6 getOwner() {
        Class cls = this.owner;
        if (cls == null) {
            return null;
        }
        if (!this.isTopLevel) {
            return ip9.a(cls);
        }
        ip9.a.getClass();
        return new ia8(cls);
    }

    @Override // ba6
    public List<Object> getParameters() {
        return getReflected().getParameters();
    }

    public abstract ba6 getReflected();

    @Override // ba6
    public ga6 getReturnType() {
        getReflected().getReturnType();
        return null;
    }

    public String getSignature() {
        return this.signature;
    }

    @Override // ba6
    public List<Object> getTypeParameters() {
        return getReflected().getTypeParameters();
    }

    @Override // ba6
    public ha6 getVisibility() {
        return getReflected().getVisibility();
    }

    @Override // ba6
    public boolean isAbstract() {
        return getReflected().isAbstract();
    }

    @Override // ba6
    public boolean isFinal() {
        return getReflected().isFinal();
    }

    @Override // ba6
    public boolean isOpen() {
        return getReflected().isOpen();
    }
}
