// default package

import java.io.Serializable;
import java.lang.annotation.Annotation;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public abstract class sa1 implements z06, Serializable {
    public static final Object NO_RECEIVER = ra1.a;
    private final boolean isTopLevel;
    private final String name;
    private final Class owner;
    protected final Object receiver;
    private transient z06 reflected;
    private final String signature;

    public sa1(Object obj, Class cls, String str, String str2, boolean z) {
        this.receiver = obj;
        this.owner = cls;
        this.name = str;
        this.signature = str2;
        this.isTopLevel = z;
    }

    @Override // z06
    public Object call(Object... objArr) {
        return getReflected().call(objArr);
    }

    @Override // z06
    public Object callBy(Map map) {
        return getReflected().callBy(map);
    }

    public z06 compute() {
        z06 z06Var = this.reflected;
        if (z06Var != null) {
            return z06Var;
        }
        z06 computeReflected = computeReflected();
        this.reflected = computeReflected;
        return computeReflected;
    }

    public z06 computeReflected() {
        ce9.a.getClass();
        return this;
    }

    @Override // y06
    public List<Annotation> getAnnotations() {
        return getReflected().getAnnotations();
    }

    public Object getBoundReceiver() {
        return this.receiver;
    }

    public String getName() {
        return this.name;
    }

    public a16 getOwner() {
        Class cls = this.owner;
        if (cls == null) {
            return null;
        }
        if (!this.isTopLevel) {
            return ce9.a(cls);
        }
        ce9.a.getClass();
        return new nz7(cls);
    }

    @Override // z06
    public List<Object> getParameters() {
        return getReflected().getParameters();
    }

    public abstract z06 getReflected();

    @Override // z06
    public e16 getReturnType() {
        getReflected().getReturnType();
        return null;
    }

    public String getSignature() {
        return this.signature;
    }

    @Override // z06
    public List<Object> getTypeParameters() {
        return getReflected().getTypeParameters();
    }

    @Override // z06
    public f16 getVisibility() {
        return getReflected().getVisibility();
    }

    @Override // z06
    public boolean isAbstract() {
        return getReflected().isAbstract();
    }

    @Override // z06
    public boolean isFinal() {
        return getReflected().isFinal();
    }

    @Override // z06
    public boolean isOpen() {
        return getReflected().isOpen();
    }
}
