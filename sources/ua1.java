// default package

import java.io.Serializable;
import java.lang.annotation.Annotation;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public abstract class ua1 implements p06, Serializable {
    public static final Object NO_RECEIVER = ta1.a;
    private final boolean isTopLevel;
    private final String name;
    private final Class owner;
    protected final Object receiver;
    private transient p06 reflected;
    private final String signature;

    public ua1(Object obj, Class cls, String str, String str2, boolean z) {
        this.receiver = obj;
        this.owner = cls;
        this.name = str;
        this.signature = str2;
        this.isTopLevel = z;
    }

    @Override // p06
    public Object call(Object... objArr) {
        return getReflected().call(objArr);
    }

    @Override // p06
    public Object callBy(Map map) {
        return getReflected().callBy(map);
    }

    public p06 compute() {
        p06 p06Var = this.reflected;
        if (p06Var != null) {
            return p06Var;
        }
        p06 computeReflected = computeReflected();
        this.reflected = computeReflected;
        return computeReflected;
    }

    public p06 computeReflected() {
        fd9.a.getClass();
        return this;
    }

    @Override // o06
    public List<Annotation> getAnnotations() {
        return getReflected().getAnnotations();
    }

    public Object getBoundReceiver() {
        return this.receiver;
    }

    public String getName() {
        return this.name;
    }

    public q06 getOwner() {
        Class cls = this.owner;
        if (cls == null) {
            return null;
        }
        if (!this.isTopLevel) {
            return fd9.a(cls);
        }
        fd9.a.getClass();
        return new t08(cls);
    }

    @Override // p06
    public List<Object> getParameters() {
        return getReflected().getParameters();
    }

    public abstract p06 getReflected();

    @Override // p06
    public u06 getReturnType() {
        getReflected().getReturnType();
        return null;
    }

    public String getSignature() {
        return this.signature;
    }

    @Override // p06
    public List<Object> getTypeParameters() {
        return getReflected().getTypeParameters();
    }

    @Override // p06
    public v06 getVisibility() {
        return getReflected().getVisibility();
    }

    @Override // p06
    public boolean isAbstract() {
        return getReflected().isAbstract();
    }

    @Override // p06
    public boolean isFinal() {
        return getReflected().isFinal();
    }

    @Override // p06
    public boolean isOpen() {
        return getReflected().isOpen();
    }
}
